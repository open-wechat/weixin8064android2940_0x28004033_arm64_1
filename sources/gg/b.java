package gg;

import com.tencent.magicbrush.biz.MBBizManager;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MBBizManager f246803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f246804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f246805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MBBizManager mBBizManager, String str, String str2) {
        super(1);
        this.f246803d = mBBizManager;
        this.f246804e = str;
        this.f246805f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer != null && !byteBuffer.isDirect()) {
            throw new IllegalArgumentException("read file callback buffer must be direct");
        }
        MBBizManager mBBizManager = this.f246803d;
        mBBizManager.nativeOnReadFileCallback(mBBizManager.f30062c, this.f246804e, this.f246805f, byteBuffer);
        return f0.f319900a;
    }
}
