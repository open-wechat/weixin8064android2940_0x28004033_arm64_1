package y30;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l30.g f428879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ro4.e f428880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l30.g gVar, ro4.e eVar) {
        super(1);
        this.f428879d = gVar;
        this.f428880e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", "parallelUploadImg[" + this.f428879d.f295486a + "] onUploadCancel", null);
        ((ap4.e) this.f428880e).f();
        return f0.f319900a;
    }
}
