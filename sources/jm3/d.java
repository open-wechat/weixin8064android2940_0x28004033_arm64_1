package jm3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.j0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.ringtone.widget.RingtoneAuthorLayout;
import java.util.ArrayList;
import java.util.Collections;
import tl3.f0;

/* loaded from: classes9.dex */
public final class d implements g {

    /* renamed from: a, reason: collision with root package name */
    public final View f281256a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f281257b;

    /* renamed from: c, reason: collision with root package name */
    public final MMAnimateView f281258c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f281259d;

    /* renamed from: e, reason: collision with root package name */
    public final View f281260e;

    /* renamed from: f, reason: collision with root package name */
    public final RingtoneAuthorLayout f281261f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f281262g;

    /* renamed from: h, reason: collision with root package name */
    public cm3.i f281263h;

    /* renamed from: i, reason: collision with root package name */
    public final j0 f281264i;

    /* renamed from: j, reason: collision with root package name */
    public final View f281265j;

    /* renamed from: k, reason: collision with root package name */
    public final View f281266k;

    public d(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f281256a = rootView;
        Context context = rootView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f281262g = context;
        this.f281264i = new j0();
        this.f281257b = (TextView) rootView.findViewById(R.id.c8n);
        this.f281258c = (MMAnimateView) rootView.findViewById(R.id.m4s);
        this.f281259d = (ImageView) rootView.findViewById(R.id.m4p);
        this.f281260e = rootView.findViewById(R.id.m4q);
        this.f281261f = (RingtoneAuthorLayout) rootView.findViewById(R.id.m4x);
        View viewFindViewById = rootView.findViewById(R.id.m5p);
        this.f281265j = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a(this));
        }
        View viewFindViewById2 = rootView.findViewById(R.id.m5q);
        this.f281266k = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new b(this));
        }
    }

    public final void b(boolean z16) {
        cm3.i iVar = this.f281263h;
        if (iVar != null && iVar.f25289n) {
            return;
        }
        MMAnimateView mMAnimateView = this.f281258c;
        if (z16) {
            if (!(mMAnimateView != null && mMAnimateView.r())) {
                if (mMAnimateView != null) {
                    mMAnimateView.setImageFilePath(f0.f(true));
                }
                if (mMAnimateView != null) {
                    mMAnimateView.x();
                }
            }
        } else if (mMAnimateView != null) {
            Context context = this.f281262g;
            kotlin.jvm.internal.o.g(context, "context");
            int iD = is4.a.d(context, R.color.f35393an);
            Drawable drawableMutate = is4.a.i(context, R.raw.icons_outlined_play2).mutate();
            kotlin.jvm.internal.o.f(drawableMutate, "mutate(...)");
            drawableMutate.setColorFilter(new PorterDuffColorFilter(Color.argb(Color.alpha(iD), Color.red(iD), Color.green(iD), Color.blue(iD)), PorterDuff.Mode.SRC_ATOP));
            drawableMutate.setAlpha(Color.alpha(iD));
            mMAnimateView.setImageDrawable(drawableMutate);
        }
        View view = this.f281260e;
        if (view == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "responseRingtonePlay", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout", "responseRingtonePlay", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
