package w62;

import androidx.appcompat.app.AppCompatActivity;
import ei0.v0;
import kotlin.jvm.internal.o;
import oh5.h;
import xd2.m;

/* loaded from: classes3.dex */
public abstract class e extends g {

    /* renamed from: b */
    public final AppCompatActivity f389177b;

    /* renamed from: c */
    public td2.b f389178c;

    /* renamed from: d */
    public final oh5.g f389179d;

    /* renamed from: e */
    public v0 f389180e;

    /* renamed from: f */
    public m f389181f;

    public e(AppCompatActivity context) {
        o.g(context, "context");
        this.f389177b = context;
        this.f389179d = h.a(new d(this));
    }

    public void e(td2.b baseRouter) {
        o.g(baseRouter, "baseRouter");
        tb2.e buContext = baseRouter.getBuContext();
        o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f389180e = baseRouter.getLiveCore();
        this.f389178c = baseRouter;
        this.f389181f = baseRouter.getData();
    }
}
