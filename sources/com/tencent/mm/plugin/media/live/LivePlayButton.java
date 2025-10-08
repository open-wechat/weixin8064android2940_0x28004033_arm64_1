package com.tencent.mm.plugin.media.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.ShrinkBox;
import com.tencent.mm.ui.ok;
import h53.n;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s43.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/media/live/LivePlayButton;", "Lcom/tencent/mm/plugin/media/view/ShrinkBox;", "Lh53/n;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LivePlayButton extends ShrinkBox implements n {

    /* renamed from: h, reason: collision with root package name */
    public long f139791h;

    /* renamed from: i, reason: collision with root package name */
    public final long f139792i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePlayButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // h53.n
    public void b(boolean z16) {
        Double dValueOf = Double.valueOf(0.75d);
        if (!z16) {
            View viewFindViewById = findViewById(R.id.f40193si0);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/media/live/LivePlayButton", "onShrinkStatusChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/media/live/LivePlayButton", "onShrinkStatusChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setPadding(b.a(1), b.a(dValueOf), b.a(1), b.a(dValueOf));
            getLayoutParams().width = -2;
            return;
        }
        View viewFindViewById2 = findViewById(R.id.f40193si0);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/media/live/LivePlayButton", "onShrinkStatusChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/media/live/LivePlayButton", "onShrinkStatusChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setPadding(b.a(dValueOf), b.a(dValueOf), b.a(dValueOf), b.a(dValueOf));
        getLayoutParams().width = b.a(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.e_4, (ViewGroup) this, true);
        setShrinkListener(this);
        TextView textView = (TextView) findViewById(R.id.f40193si0);
        textView.setTextSize(12 * Math.min(1.125f, is4.a.q(textView.getContext())));
        ok.i(textView.getPaint());
        int iA = b.a(1);
        Double dValueOf = Double.valueOf(0.75d);
        setPadding(iA, b.a(dValueOf), b.a(1), b.a(dValueOf));
        this.f139792i = 100L;
    }
}
