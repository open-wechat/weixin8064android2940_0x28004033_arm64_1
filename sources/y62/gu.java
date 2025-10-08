package y62;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import java.util.LinkedList;
import wq4.wu3;

/* loaded from: classes3.dex */
public final class gu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f430765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ju f430766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(qb2.fd fdVar, ju juVar, String str) {
        super(0);
        this.f430765d = fdVar;
        this.f430766e = juVar;
        this.f430767f = str;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        gi0 gi0Var;
        qb2.fd fdVar = this.f430765d;
        qb2.jd jdVar = fdVar instanceof qb2.jd ? (qb2.jd) fdVar : null;
        wu3 wu3Var = wu3.LOADING;
        if (jdVar != null) {
            jdVar.s(wu3Var);
        }
        if (fdVar != null && (gi0Var = (gi0) this.f430766e.E3(gi0.class)) != null) {
            String str = this.f430767f;
            if (str == null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(fdVar);
                gi0Var.u1(linkedList);
            } else {
                gi0Var.v1(wu3Var, str);
            }
        }
        return oh5.f0.f319900a;
    }
}
