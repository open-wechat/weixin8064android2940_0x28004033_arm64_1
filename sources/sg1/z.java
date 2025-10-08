package sg1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MigrationBannerEntryEvent;
import com.tencent.mm.plugin.backup.migration.MigrationBanner$entryEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import sg1.t;
import sg1.w;
import sg1.z;
import tt.u;

/* loaded from: classes7.dex */
public final class z extends yp4.b implements m {

    /* renamed from: m */
    public TextView f355987m;

    /* renamed from: n */
    public WeImageView f355988n;

    /* renamed from: o */
    public WeImageView f355989o;

    /* renamed from: p */
    public w f355990p;

    /* renamed from: q */
    public final MigrationBanner$entryEventListener$1 f355991q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.backup.migration.MigrationBanner$entryEventListener$1, com.tencent.mm.sdk.event.IListener] */
    public z(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        w wVar = w.f355963d;
        this.f355990p = wVar;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r16 = new IListener<MigrationBannerEntryEvent>(b0Var) { // from class: com.tencent.mm.plugin.backup.migration.MigrationBanner$entryEventListener$1
            {
                this.__eventId = 762628434;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                MigrationBannerEntryEvent event = (MigrationBannerEntryEvent) iEvent;
                o.g(event, "event");
                boolean z16 = ((t) ((u) n0.c(u.class))).f355948h;
                StringBuilder sb6 = new StringBuilder("[entryEventListener] showType=");
                z zVar = this.f87129d;
                sb6.append(zVar.f355990p);
                sb6.append(", shouldShowBanner=");
                sb6.append(z16);
                m2.j("MM.Mig.MigrationBanner", sb6.toString(), null);
                if (z16) {
                    if (zVar.f355990p == w.f355965f) {
                        return false;
                    }
                    zVar.f355990p = w.f355964e;
                    zVar.j();
                    return false;
                }
                if (zVar.f355990p == w.f355964e) {
                    zVar.f355990p = w.f355963d;
                }
                if (zVar.f355990p == w.f355965f || !zVar.f438414i) {
                    return false;
                }
                WeImageView weImageView = zVar.f355989o;
                if (weImageView == null) {
                    o.o("closeIcon");
                    throw null;
                }
                weImageView.setVisibility(4);
                zVar.e();
                return false;
            }
        };
        this.f355991q = r16;
        i0.f355834a.i(this);
        if (((t) ((tt.u) bv4.n0.c(tt.u.class))).f355948h) {
            this.f355990p = w.f355964e;
        } else {
            this.f355990p = wVar;
        }
        r16.alive();
    }

    @Override // yp4.b
    public void a() {
        i0.f355834a.k(this);
        dead();
    }

    @Override // yp4.b
    public int c() {
        return R.layout.jk;
    }

    @Override // yp4.b
    public int d() {
        return 3;
    }

    @Override // yp4.b
    public void i(View view) {
        m2.j("MM.Mig.MigrationBanner", "[onInitializeView] innerView=" + view, null);
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.ac7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f355987m = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ac6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f355988n = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.close_icon);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f355989o = (WeImageView) viewFindViewById3;
        view.setOnClickListener(new x(this));
        WeImageView weImageView = this.f355989o;
        if (weImageView != null) {
            weImageView.setOnClickListener(y.f355980d);
        } else {
            kotlin.jvm.internal.o.o("closeIcon");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01d4  */
    @Override // yp4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.z.j():boolean");
    }

    @Override // sg1.m
    public void v2() throws Throwable {
        this.f355990p = w.f355965f;
        j();
    }
}
