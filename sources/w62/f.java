package w62;

import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import qb2.dd;
import qb2.nc;
import wq4.al2;
import xd2.m;

/* loaded from: classes3.dex */
public abstract class f extends g {

    /* renamed from: b, reason: collision with root package name */
    public final AppCompatActivity f389182b;

    /* renamed from: c, reason: collision with root package name */
    public td2.c f389183c;

    /* renamed from: d, reason: collision with root package name */
    public m f389184d;

    /* renamed from: e, reason: collision with root package name */
    public al2 f389185e;

    public f(AppCompatActivity context) {
        o.g(context, "context");
        this.f389182b = context;
    }

    public final View e(int i16, View root) {
        o.g(root, "root");
        View viewInflate = ((ViewStub) root.findViewById(i16)).inflate();
        o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public td2.c f() {
        return this.f389183c;
    }

    public final AppCompatActivity g() {
        return this.f389182b;
    }

    public dd h() {
        return nc.f334681a.j(this.f389183c);
    }

    public void i(td2.c baseRouter, al2 al2Var) {
        o.g(baseRouter, "baseRouter");
        this.f389184d = baseRouter.getData();
        tb2.e buContext = baseRouter.getBuContext();
        o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f389183c = baseRouter;
        this.f389185e = al2Var;
    }

    public final View j(int i16, View root) {
        o.g(root, "root");
        ViewStub viewStub = (ViewStub) root.findViewById(i16);
        if (viewStub != null) {
            return viewStub.inflate();
        }
        return null;
    }
}
