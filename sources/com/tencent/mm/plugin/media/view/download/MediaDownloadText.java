package com.tencent.mm.plugin.media.view.download;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.ShrinkBox;
import com.tencent.mm.ui.ok;
import h53.n;
import i53.a;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import l43.k;
import t43.b;
import t43.e;
import t43.f;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00048\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/media/view/download/MediaDownloadText;", "Lcom/tencent/mm/plugin/media/view/ShrinkBox;", "Li53/a;", "Lh53/n;", "Lkotlinx/coroutines/x0;", "p", "Lkotlinx/coroutines/x0;", "getScope", "()Lkotlinx/coroutines/x0;", "scope", "Lt43/b;", "q", "Lt43/b;", "getLiveInfo", "()Lt43/b;", "setLiveInfo", "(Lt43/b;)V", "liveInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MediaDownloadText extends ShrinkBox implements a, n {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f139805r = 0;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f139806h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f139807i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f139808m;

    /* renamed from: n, reason: collision with root package name */
    public final View f139809n;

    /* renamed from: o, reason: collision with root package name */
    public final View f139810o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final x0 scope;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public b liveInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaDownloadText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // h53.n
    public void b(boolean z16) {
        d();
    }

    public final void c(TextView textView) {
        textView.setTextSize(12 * Math.min(1.125f, is4.a.q(getContext())));
        ok.i(textView.getPaint());
    }

    public final void d() {
        String string;
        b bVar = this.liveInfo;
        if (bVar != null) {
            long j16 = bVar.f361408b + bVar.f361410d;
            if (j16 < 0) {
                string = "";
            } else {
                BigDecimal bigDecimal = new BigDecimal(j16);
                float fFloatValue = bigDecimal.divide(new BigDecimal(1048576), 2, 0).floatValue();
                if (fFloatValue > 1.0f) {
                    string = ((int) fFloatValue) + "MB";
                } else {
                    float fFloatValue2 = bigDecimal.divide(new BigDecimal(1024), 2, 0).floatValue();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append((int) fFloatValue2);
                    sb6.append('K');
                    string = sb6.toString();
                }
            }
            String strR = this.f139799f ? is4.a.r(getContext(), R.string.nvq) : is4.a.r(getContext(), R.string.nvp);
            TextView textView = this.f139806h;
            textView.setText(strR);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(getContext().getColor(R.color.adi)), 0, string.length(), 33);
            textView.append(" ");
            textView.append(spannableString);
            getLayoutParams().width = ((int) textView.getPaint().measureText(textView.getText().toString())) + ((int) (is4.a.h(getContext(), R.dimen.f36490c9) * 2));
        }
    }

    public void e(k info, e state, f extraInfo) {
        o.g(info, "info");
        o.g(state, "state");
        o.g(extraInfo, "extraInfo");
        clearAnimation();
        int iOrdinal = state.ordinal();
        ViewGroup viewGroup = this.f139807i;
        TextView textView = this.f139806h;
        if (iOrdinal != 0) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                textView.setVisibility(4);
                viewGroup.setVisibility(0);
                StringBuilder sb6 = new StringBuilder();
                sb6.append((int) (extraInfo.f361434d * 100.0f));
                sb6.append('%');
                this.f139808m.setText(sb6.toString());
                View view = this.f139809n;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f139810o;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (iOrdinal == 4) {
                textView.setVisibility(4);
                viewGroup.setVisibility(8);
                View view3 = this.f139809n;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f139810o;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                l.d(this.scope, null, null, new i53.c(this, null), 3, null);
                return;
            }
            if (iOrdinal == 5) {
                setVisibility(8);
                textView.setVisibility(4);
                viewGroup.setVisibility(8);
                View view5 = this.f139810o;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (iOrdinal != 6) {
                return;
            }
        }
        textView.setVisibility(0);
        d();
        viewGroup.setVisibility(8);
        View view6 = this.f139809n;
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal4 = c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.f139810o;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/media/view/download/MediaDownloadText", "updateState", "(Lcom/tencent/mm/plugin/media/adapter/IMediaInfo;Lcom/tencent/mm/plugin/media/live/state/LiveState;Lcom/tencent/mm/plugin/media/live/state/LiveStateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final b getLiveInfo() {
        return this.liveInfo;
    }

    public final x0 getScope() {
        return this.scope;
    }

    public final void setLiveInfo(b bVar) {
        this.liveInfo = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDownloadText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.scope = y0.b();
        LayoutInflater.from(context).inflate(R.layout.e_0, (ViewGroup) this, true);
        setShrinkListener(this);
        View viewFindViewById = findViewById(R.id.u2v);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f139806h = textView;
        View viewFindViewById2 = findViewById(R.id.t8a);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f139807i = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t8b);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f139808m = textView2;
        View viewFindViewById4 = findViewById(R.id.t8_);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f139809n = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.t88);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f139810o = viewFindViewById5;
        c(textView);
        c(textView2);
    }
}
