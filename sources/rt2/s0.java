package rt2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.s2;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class s0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f349523f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f349524g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f349525h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f349526i;

    /* renamed from: m, reason: collision with root package name */
    public st2.j f349527m;

    /* renamed from: n, reason: collision with root package name */
    public final long f349528n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349523f = "MicroMsg.AlbumTimeHeaderUIC";
        this.f349525h = oh5.h.a(new q0(this));
        this.f349526i = oh5.h.a(new r0(this));
        this.f349528n = 150L;
    }

    @Override // rt2.c
    public void K3(s2 oldMode, s2 newMode) {
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
        String str = this.f349523f;
        m2.j(str, "onSelectModeChanged: oldMode=" + oldMode + ", newMode=" + newMode, null);
        if (oldMode == newMode) {
            return;
        }
        if (newMode != s2.NORMAL) {
            this.f349524g = true;
            c2 adapter = I3().getAdapter();
            M3(adapter instanceof qt2.a ? (qt2.a) adapter : null);
            return;
        }
        this.f349524g = false;
        if (L3().getVisibility() == 0) {
            st2.j jVar = new st2.j(L3(), false, this.f349528n, null, 8, null);
            this.f349527m = jVar;
            jVar.run();
            this.f349527m = null;
            m2.j(str, "hideNewTimeHeader: ", null);
        }
    }

    public final View L3() {
        Object value = ((oh5.n) this.f349525h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void M3(qt2.a aVar) {
        String string;
        if (this.f349524g) {
            String str = null;
            if (L3().getVisibility() != 0) {
                if (this.f349527m == null) {
                    st2.j jVar = new st2.j(L3(), true, this.f349528n, null, 8, null);
                    this.f349527m = jVar;
                    jVar.run();
                }
                StringBuilder sb6 = new StringBuilder("showNewTimeHeader: visible=");
                sb6.append(L3().getVisibility() == 0);
                sb6.append(", alpha=");
                sb6.append(L3().getAlpha());
                m2.j(this.f349523f, sb6.toString(), null);
            }
            if (aVar != null) {
                int iW = J3().w();
                LinkedList linkedList = aVar.f339709r;
                if (iW < linkedList.size()) {
                    iW = linkedList.size();
                }
                GalleryItem$MediaItem galleryItem$MediaItemA = aVar.A(iW);
                if (galleryItem$MediaItemA != null) {
                    if (x8.K0(galleryItem$MediaItemA.f130054r)) {
                        Date date = new Date(galleryItem$MediaItemA.f130048i);
                        com.tencent.mm.ui.gridviewheaders.a.e().getClass();
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        string = aVar.f339699e.getString(R.string.bnd, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
                    } else {
                        string = galleryItem$MediaItemA.f130054r;
                    }
                    str = string;
                } else {
                    str = "";
                }
            }
            String str2 = str != null ? str : "";
            Object value = ((oh5.n) this.f349526i).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((TextView) value).setText(str2);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0.N3(n0Var, this, 0, 2, null);
        }
    }
}
