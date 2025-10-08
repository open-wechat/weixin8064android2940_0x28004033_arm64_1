package tt2;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import tt2.b;
import tw4.d5;

/* loaded from: classes4.dex */
public abstract class b extends d5 {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f366969k = 0;

    /* renamed from: c, reason: collision with root package name */
    public final Context f366970c;

    /* renamed from: d, reason: collision with root package name */
    public long f366971d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f366972e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f366973f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f366974g;

    /* renamed from: h, reason: collision with root package name */
    public int f366975h;

    /* renamed from: i, reason: collision with root package name */
    public long f366976i;

    /* renamed from: j, reason: collision with root package name */
    public long f366977j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, boolean z16, long j16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f366970c = context;
        this.f366971d = j16;
        this.f366973f = new Rect();
        m2.j("MicroMsg.MaasAlbumTipPopup", "init: ", null);
        setOutsideTouchable(z16);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        dt2.m mVar = (dt2.m) this;
        if (mVar.f215991m == 0) {
            mVar.f215991m = R.layout.dm7;
        }
        setContentView(layoutInflaterFrom.inflate(mVar.f215991m, (ViewGroup) null));
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.gallery.view.AbsAutoDismissTipsPopup$startObserveLifecycle$1
                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    b bVar = this.f130241d;
                    bVar.getClass();
                    m2.j("MicroMsg.MaasAlbumTipPopup", "life onDestroy: ", null);
                    bVar.dismiss();
                    ((MMActivity) bVar.f366970c).getLifecycle().c(this);
                }

                @l0(m.ON_RESUME)
                public final void onResume() {
                    b bVar = this.f130241d;
                    bVar.getClass();
                    m2.j("MicroMsg.MaasAlbumTipPopup", "life onResume: ", null);
                    bVar.b();
                }

                @l0(m.ON_START)
                public final void onStart() {
                    this.f130241d.getClass();
                    m2.j("MicroMsg.MaasAlbumTipPopup", "life onStart: ", null);
                }

                @l0(m.ON_STOP)
                public final void onStop() {
                    b bVar = this.f130241d;
                    bVar.getClass();
                    m2.j("MicroMsg.MaasAlbumTipPopup", "life onStop: ", null);
                    bVar.a();
                }
            });
        }
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("removeDismissTask: ");
        Runnable runnable = this.f366972e;
        sb6.append(runnable != null ? Integer.valueOf(runnable.hashCode()) : null);
        m2.j("MicroMsg.MaasAlbumTipPopup", sb6.toString(), null);
        if (this.f366972e != null) {
            this.f366971d -= System.currentTimeMillis() - this.f366976i;
            View contentView = getContentView();
            if (contentView != null) {
                contentView.removeCallbacks(this.f366972e);
            }
            this.f366972e = null;
        }
    }

    public final void b() {
        StringBuilder sb6 = new StringBuilder("startDismissTask: ");
        Runnable runnable = this.f366972e;
        sb6.append(runnable != null ? Integer.valueOf(runnable.hashCode()) : null);
        sb6.append(", ");
        sb6.append(this.f366971d);
        sb6.append(", ");
        sb6.append(isShowing());
        m2.j("MicroMsg.MaasAlbumTipPopup", sb6.toString(), null);
        if (isShowing() && this.f366972e == null && this.f366971d > 0) {
            this.f366972e = new a(this);
            View contentView = getContentView();
            if (contentView != null) {
                contentView.postDelayed(this.f366972e, this.f366971d);
            }
            this.f366976i = System.currentTimeMillis();
        }
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        m2.j("MicroMsg.MaasAlbumTipPopup", "dismiss: ", null);
        super.dismiss();
        a();
    }
}
