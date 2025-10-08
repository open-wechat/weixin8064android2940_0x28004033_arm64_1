package dp2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import ap2.r;
import ap2.s;
import ap2.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.f9;
import com.tencent.mm.plugin.finder.assist.i9;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public final class h extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f215283d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f215284e;

    /* renamed from: f, reason: collision with root package name */
    public w f215285f;

    /* renamed from: g, reason: collision with root package name */
    public long f215286g;

    /* renamed from: h, reason: collision with root package name */
    public long f215287h;

    /* renamed from: i, reason: collision with root package name */
    public String f215288i;

    /* renamed from: m, reason: collision with root package name */
    public final i9 f215289m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f215283d = oh5.h.a(new g(activity));
        this.f215284e = oh5.h.a(new a(activity));
        this.f215288i = "";
        this.f215289m = f9.a(i9.f96777f, getContext(), getContext().getResources().getString(R.string.f9y), 500L, null, 8, null);
    }

    public final TextView B3() {
        Object value = ((n) this.f215284e).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.alo;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f215285f = new w(getActivity());
        Object value = ((n) this.f215283d).getValue();
        o.f(value, "getValue(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) value;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        wxRecyclerView.setAdapter(this.f215285f);
        sj.a(B3());
        w wVar = this.f215285f;
        if (wVar != null) {
            wVar.f8576r = new b(this);
        }
        if (wVar != null) {
            wVar.f8575q = new c(wxRecyclerView);
        }
        B3().setOnClickListener(new f(this));
        this.f215286g = getIntent().getLongExtra("finderlivecreateparamliveid", 0L);
        this.f215287h = getIntent().getLongExtra("finderlivecreateparamobjectid", 0L);
        String stringExtra = getIntent().getStringExtra("finderlivecreateparamnonceobjectid");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f215288i = stringExtra;
        w wVar2 = this.f215285f;
        if (wVar2 != null) {
            r rVar = new r("", new s(false, 0, null, 7, null), 0);
            List list = wVar2.f8566e;
            list.add(rVar);
            list.add(new r("", new s(false, 0, null, 7, null), 2));
            list.add(new r("", new s(false, 0, null, 7, null), 2));
            list.add(new r("", new s(false, 0, null, 7, null), 1));
            wVar2.notifyDataSetChanged();
            wVar2.f8572n = true;
        }
    }
}
