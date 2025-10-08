package vk2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.tools.o3;
import md2.k4;
import tw4.t4;

/* loaded from: classes.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f383869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f383872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f383873h;

    public q(Context context, String str, String str2, r rVar, long j16) {
        this.f383869d = context;
        this.f383870e = str;
        this.f383871f = str2;
        this.f383872g = rVar;
        this.f383873h = j16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        Context context = this.f383869d;
        View viewInflate = View.inflate(context, R.layout.axf, null);
        EditText editText = (EditText) viewInflate.findViewById(R.id.hda);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.f40661ct2);
        imageView.setImageDrawable(gk.e(a3.f181960a, R.raw.icons_filled_close2, context.getResources().getColor(R.color.BW_0_Alpha_0_3)));
        k4.f304092a.Y2(editText, null, 30, 15, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new m(editText, imageView));
        imageView.setOnClickListener(new n(editText));
        String str = this.f383870e;
        editText.setText(str);
        editText.postDelayed(new o(editText, str, this.f383872g), 300L);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.t(this.f383871f);
        r1Var.d(viewInflate);
        r1Var.b(new p(this.f383869d, this.f383872g, this.f383873h, editText, this.f383870e));
        r1Var.o();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
        LinearLayout linearLayout = g0Var.f198403f;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(R.drawable.aun);
        }
        g0Var.v(context.getResources().getColor(R.color.a0c));
        g0Var.f198406i.setTextColor(ColorStateList.valueOf(context.getResources().getColor(R.color.a0c)));
    }
}
