package com.tencent.mm.plugin.sns.ui.wsfold.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import d05.z;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rz3.d0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/wsfold/view/SnsWsRelativeLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SnsWsRelativeLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f161591d;

    public SnsWsRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161591d = new ArrayList();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.wsfold.view.SnsWsRelativeLayout");
        if (motionEvent == null) {
            SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.wsfold.view.SnsWsRelativeLayout");
            return true;
        }
        if (motionEvent.getAction() == 0) {
            Iterator it = this.f161591d.iterator();
            while (it.hasNext()) {
                ((d0) it.next()).Z0(motionEvent);
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.ui.wsfold.view.SnsWsRelativeLayout");
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ui.wsfold.view.SnsWsRelativeLayout");
        super.onFinishInflate();
        ArrayList arrayList = this.f161591d;
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.add(zVar.a((AppCompatActivity) context).a(SnsWsFoldInputUIC.class));
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ui.wsfold.view.SnsWsRelativeLayout");
    }

    public SnsWsRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161591d = new ArrayList();
    }
}
