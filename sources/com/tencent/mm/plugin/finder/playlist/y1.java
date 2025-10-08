package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import fk2.f3;
import java.util.Map;
import wq4.ag2;
import wq4.al2;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class y1 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f115591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f115593c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f115594d;

    public y1(z1 z1Var, c75.s0 s0Var, a2 a2Var, int i16) {
        this.f115591a = z1Var;
        this.f115592b = s0Var;
        this.f115593c = a2Var;
        this.f115594d = i16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        ss0 ss0Var;
        ag2 ag2Var;
        z1 z1Var = this.f115591a;
        z1Var.getClass();
        Context context = this.f115592b.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        qh5.m mVar = new qh5.m();
        a2 a2Var = this.f115593c;
        mVar.put("source_feedid", ah0.v.t(a2Var.f115353e));
        mVar.put("session_buffer", ((f3) bv4.n0.c(f3.class)).Md(a2Var.getFeedObject().getFeedObject().getId(), al2VarJ3.getInteger(5)));
        mVar.put("finder_tab_context_id", al2VarJ3.getString(2));
        mVar.put("finder_context_id", al2VarJ3.getString(1));
        mVar.put(oa.b.INDEX, Integer.valueOf(this.f115594d));
        mVar.put("feed_id", ah0.v.t(a2Var.getFeedObject().getFeedObject().getId()));
        mVar.put("author_finder_username", a2Var.getFeedObject().getUserName());
        zd2 object_extend = a2Var.getFeedObject().getFeedObject().getObject_extend();
        boolean z16 = z1Var.f115604h;
        if (object_extend != null && (ag2Var = (ag2) object_extend.getCustom(39)) != null) {
            qi2.m mVar2 = new qi2.m(ag2Var);
            mVar.put("comment_scene", Integer.valueOf(z16 ? 345 : 344));
            mVar.put("collection_feed_num", Integer.valueOf(mVar2.f()));
            mVar.put("is_intelligent_collection", 0);
            mVar.put("collection_id", ah0.v.t(mVar2.m()));
            return mVar;
        }
        zd2 object_extend2 = a2Var.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend2 == null || (ss0Var = (ss0) object_extend2.getCustom(0)) == null) {
            ph5.b1.b(mVar);
            return null;
        }
        mVar.put("comment_scene", Integer.valueOf(z16 ? u51.p.CTRL_INDEX : u51.a0.CTRL_INDEX));
        mVar.put("collection_feed_num", Integer.valueOf(ss0Var.getInteger(4)));
        mVar.put("is_intelligent_collection", Integer.valueOf(j42.p.b(ss0Var) ? 1 : 0));
        mVar.put("collection_id", ah0.v.t(ss0Var.getLong(0)));
        return mVar;
    }
}
