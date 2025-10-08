package com.tme.karaoke.lib_singresource;

import com.tencent.cso.CsoLoader;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import di5.l;
import ie0.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c1;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J!\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 \u00a8\u0006\t"}, d2 = {"Lcom/tme/karaoke/lib_singresource/DecryptMedia;", "", "", "fileOffset", "Ljava/nio/ByteBuffer;", "buffer", "", "len", "decrypt_native", "lib_singresource_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DecryptMedia {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f204651d;

    /* renamed from: a, reason: collision with root package name */
    public final l f204652a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f204653b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f204654c;

    static {
        try {
            if (f204651d) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("singdecrypt");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tme/karaoke/lib_singresource/DecryptMedia", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tme/karaoke/lib_singresource/DecryptMedia", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            f204651d = true;
        } catch (Throwable th6) {
            th6.toString();
        }
    }

    public DecryptMedia(l lVar, int i16, i iVar) {
        this.f204652a = (i16 & 1) != 0 ? null : lVar;
    }

    private final native int decrypt_native(long fileOffset, ByteBuffer buffer, int len);

    public final int a(long j16, byte[] buffer, int i16) {
        o.g(buffer, "buffer");
        if (!f204651d) {
            i16 = -1000;
        } else if (i16 == 0) {
            i16 = 0;
        } else {
            if (this.f204653b == null) {
                this.f204653b = ByteBuffer.allocateDirect(i16);
            }
            ByteBuffer byteBufferAllocateDirect = this.f204653b;
            if (byteBufferAllocateDirect == null) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            }
            int i17 = i16;
            while (i17 > 0) {
                byteBufferAllocateDirect.clear();
                int iMin = Math.min(Math.min(i16, byteBufferAllocateDirect.limit()), i17);
                int i18 = i16 - i17;
                byteBufferAllocateDirect.put(buffer, i18, iMin);
                int iDecrypt_native = decrypt_native((i16 + j16) - i17, byteBufferAllocateDirect, iMin);
                if (iDecrypt_native < 0) {
                    return iDecrypt_native;
                }
                byteBufferAllocateDirect.flip();
                byteBufferAllocateDirect.get(buffer, i18, iMin);
                i17 -= iMin;
            }
        }
        synchronized (DecryptMedia.class) {
            if (!this.f204654c) {
                this.f204654c = true;
                l lVar = this.f204652a;
                if (lVar != null) {
                    oh5.l[] lVarArr = new oh5.l[2];
                    lVarArr[0] = new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16 >= 0 ? "0" : String.valueOf(i16));
                    lVarArr[1] = new oh5.l("type", "decryptMedia");
                    lVar.invoke(c1.j(lVarArr));
                }
            }
        }
        return i16;
    }
}
