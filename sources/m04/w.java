package m04;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class w extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f301860d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f301861e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f301862f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(View itemView, Context uiContext) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(uiContext, "uiContext");
        this.f301860d = uiContext;
        this.f301861e = oh5.h.a(new s(itemView));
        this.f301862f = oh5.h.a(new v(itemView));
    }

    public final void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
        this.itemView.setBackgroundResource(i16);
        SnsMethodCalculate.markEndTimeMs("setBackgroundResource", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder");
    }
}
