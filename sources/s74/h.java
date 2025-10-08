package s74;

import com.tencent.pigeon.ting.UploadLocalPhotoResult;
import f74.t2;
import f74.v4;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f353597d;

    public h(j jVar) {
        this.f353597d = jVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        hu0.j1 j1Var = (hu0.j1) obj;
        int iOrdinal = j1Var.f264993a.ordinal();
        j jVar = this.f353597d;
        if (iOrdinal == 3) {
            g gVar = jVar.f353610a;
            if (gVar != null) {
                ((t2) gVar).a(j1Var.f264995c, "upload fail, ret:" + j1Var.f264995c + ", sceneResult:" + j1Var.f264998f);
            }
        } else if (iOrdinal != 4) {
            v4.e("upload action:" + j1Var.f264993a + ", ret:" + j1Var.f264995c, jVar.f353611b);
        } else {
            dm.g gVar2 = j1Var.f264998f;
            String str = gVar2 != null ? gVar2.field_fileUrl : null;
            if (str != null) {
                v4.g("upload success, ret:" + j1Var.f264995c + " url:" + str, jVar.f353611b);
                g gVar3 = jVar.f353610a;
                if (gVar3 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    ((t2) gVar3).f226977a.invoke(Result.m310boximpl(Result.m311constructorimpl(new UploadLocalPhotoResult(0L, null, str, 2, null))));
                }
            } else {
                g gVar4 = jVar.f353610a;
                if (gVar4 != null) {
                    ((t2) gVar4).a(-1, "fileUrl is null");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
