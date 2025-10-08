package mr0;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.f6;
import com.tencent.mm.feature.emoji.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ IEmojiInfo f306296d;

    /* renamed from: e */
    public final /* synthetic */ r6 f306297e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(IEmojiInfo iEmojiInfo, r6 r6Var, Continuation continuation) {
        super(2, continuation);
        this.f306296d = iEmojiInfo;
        this.f306297e = r6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f306296d, this.f306297e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        byte[] bArrZ;
        int iT;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r6 r6Var = g.f306298a;
        IEmojiInfo iEmojiInfo = this.f306296d;
        kotlin.jvm.internal.o.g(iEmojiInfo, "<this>");
        r6 tempFile = this.f306297e;
        kotlin.jvm.internal.o.g(tempFile, "tempFile");
        if (iEmojiInfo.getGroup() == 17) {
            bArrZ = rj.f.b(nt1.e.a(a3.f181960a, iEmojiInfo.getName()));
        } else if (iEmojiInfo.N1()) {
            Bitmap bitmapC0 = iEmojiInfo.c0(a3.f181960a);
            kotlin.jvm.internal.o.f(bitmapC0, "getStaticBitmap(...)");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapC0.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            bArrZ = byteArrayOutputStream.toByteArray();
            kotlin.jvm.internal.o.f(bArrZ, "toByteArray(...)");
        } else {
            ((p1) ((f6) n0.c(f6.class))).getClass();
            bArrZ = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa().z((EmojiInfo) iEmojiInfo);
        }
        if (bArrZ == null) {
            iT = -100;
        } else {
            iT = bArrZ.length == 0 ? -101 : w6.T(tempFile.o(), bArrZ, 0, bArrZ.length);
        }
        return new Integer(iT);
    }
}
