package vi3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i0 implements ki3.r2 {

    /* renamed from: d */
    public final li3.a f382559d;

    /* renamed from: e */
    public final oh5.g f382560e;

    /* renamed from: f */
    public final oh5.g f382561f;

    /* renamed from: g */
    public final oh5.g f382562g;

    /* renamed from: h */
    public final Context f382563h;

    public i0(ViewGroup parent, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f382559d = kitContext;
        this.f382560e = oh5.h.a(new h0(parent));
        this.f382561f = oh5.h.a(new g0(parent));
        this.f382562g = oh5.h.a(new f0(parent));
        this.f382563h = parent.getContext();
    }

    public final RecyclerView a() {
        Object value = ((oh5.n) this.f382560e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final void b() {
        int i16 = this.f382559d.A3(10) == 0 ? R.raw.icons_filled_more2 : R.raw.icons_outlined_more2;
        Object value = ((oh5.n) this.f382561f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageView) value).s(i16, R.color.an);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        b();
        a().setAlpha(0.0f);
        Object value = ((oh5.n) this.f382561f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageView) value).setOnClickListener(new u(this));
        a().setLayoutManager(new WxLinearLayoutManager(this.f382563h, 0, false));
        a().setAdapter(new x(this));
        y yVar = new y(this);
        li3.a aVar = this.f382559d;
        aVar.D3(10, yVar);
        aVar.D3(16, new z(this));
        aVar.E3(new e0(this));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        Object value = ((oh5.n) this.f382562g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((oh5.n) this.f382561f).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((WeImageView) value2).setVisibility(i16);
    }
}
