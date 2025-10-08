package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.j0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jq6;

/* loaded from: classes11.dex */
public class t implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f220559d;

    public t(u uVar) {
        this.f220559d = uVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        u uVar = this.f220559d;
        nd4.d0.a(uVar.f220560h, "onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
        if (i16 != 0 || i17 != 0) {
            m2.s(uVar.f220560h, "onSceneEnd: error %d %d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        } else {
            jq6 jq6Var = (jq6) uVar.f220545d.f66620a.f66594a;
            if (jq6Var != null) {
                j0.n(jq6Var.f402630e, jq6Var.f402631f, 0);
            }
        }
    }
}
