package dg3;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI;
import com.tencent.mm.ui.component.UIComponent;
import nt0.w6;
import nt0.x7;
import yy0.t1;

/* loaded from: classes3.dex */
public final class k extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f211175d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f211176e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f211177f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f211178g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f211175d = oh5.h.a(new f(activity));
        this.f211176e = oh5.h.a(new j(activity));
        this.f211177f = oh5.h.a(new g(activity));
        this.f211178g = oh5.h.a(new i(activity));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("Contact_Nick");
        rt.c0 c0Var = (rt.c0) n0.c(rt.c0.class);
        oh5.g gVar = this.f211178g;
        String strL6 = ((NewBizInfoAuthMainUI) ((oh5.n) gVar).getValue()).L6();
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(strL6);
        if (bitmapA != null) {
            ((ImageView) ((oh5.n) this.f211175d).getValue()).setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmapA, false, bitmapA.getWidth() * 0.5f));
        }
        TextView textView = (TextView) ((oh5.n) this.f211177f).getValue();
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView != null ? textView.getPaint() : null;
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        if (t1.b(stringExtra) || kotlin.jvm.internal.o.b(stringExtra, ((NewBizInfoAuthMainUI) ((oh5.n) gVar).getValue()).L6())) {
            ((w6) x7.a()).a(((NewBizInfoAuthMainUI) ((oh5.n) gVar).getValue()).L6(), "", new h(this, stringExtra));
        } else {
            ((TextView) ((oh5.n) this.f211176e).getValue()).setText(stringExtra);
        }
    }
}
