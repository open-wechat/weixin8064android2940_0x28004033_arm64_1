package kx3;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import u3.j;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f294496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f294497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f294498f;

    public d(Context context, TextView textView, TextView textView2) {
        this.f294496d = context;
        this.f294497e = textView;
        this.f294498f = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$createPostSheetSpringMenuItem$1$onMenuItemViewCustomize$1");
        Object obj = j.f369215a;
        Context context = this.f294496d;
        int iA = u3.f.a(context, R.color.af9);
        this.f294497e.setTextColor(iA);
        TextView textView = this.f294498f;
        textView.setTextColor(iA);
        textView.setContentDescription(context.getString(R.string.m6q));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic$createPostSheetSpringMenuItem$1$onMenuItemViewCustomize$1");
    }
}
