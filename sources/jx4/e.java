package jx4;

import android.app.Activity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.t1;
import ej.m;
import java.util.List;

/* loaded from: classes6.dex */
public final class e implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f284593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f284594b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f284595c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f284596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f284597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f284598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f284599g;

    public e(Activity activity, i1 i1Var, List list, d3 d3Var, j jVar, di5.a aVar, m mVar) {
        this.f284593a = activity;
        this.f284594b = i1Var;
        this.f284595c = list;
        this.f284596d = d3Var;
        this.f284597e = jVar;
        this.f284598f = aVar;
        this.f284599g = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            g.f284607a.a(this.f284593a, this.f284594b, this.f284595c, this.f284596d, this.f284597e, this.f284598f, this.f284599g);
        }
    }
}
