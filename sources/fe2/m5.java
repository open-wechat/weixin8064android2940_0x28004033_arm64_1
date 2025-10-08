package fe2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p5 f228233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(p5 p5Var) {
        super(1);
        this.f228233d = p5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        FinderObject finderObject = (FinderObject) obj;
        p5 p5Var = this.f228233d;
        com.tencent.mm.sdk.platformtools.m2.j(p5Var.f228274f, "checkEnterTargetLiveRoom result:" + finderObject, null);
        if (finderObject == null) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Sa(5, String.valueOf(((zd2.x0) p5Var.c(zd2.x0.class)).f444313m), String.valueOf(((zd2.x0) p5Var.c(zd2.x0.class)).f444317q.getLong(0)));
        } else {
            ah0.v.V(new n5(p5Var, finderObject));
        }
        return oh5.f0.f319900a;
    }
}
