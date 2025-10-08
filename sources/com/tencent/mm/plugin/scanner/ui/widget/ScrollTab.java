package com.tencent.mm.plugin.scanner.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import fo3.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0013\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScrollTab;", "Landroid/widget/LinearLayout;", "Lfo3/g;", "", "getTabId", "", "getTabTitle", "tabId", "Loh5/f0;", "setTabId", "tabTitle", "setTabTitle", "", "enable", "setTabEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ScrollTab extends LinearLayout implements g {

    /* renamed from: d, reason: collision with root package name */
    public TextView f150435d;

    /* renamed from: e, reason: collision with root package name */
    public int f150436e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollTab(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // fo3.g
    /* renamed from: getTabId, reason: from getter */
    public int getF150436e() {
        return this.f150436e;
    }

    public String getTabTitle() {
        TextView textView = this.f150435d;
        if (textView != null) {
            return textView.getText().toString();
        }
        o.o("tabTitle");
        throw null;
    }

    @Override // fo3.g
    public void setTabEnabled(boolean z16) {
        if (z16) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.3f);
        }
    }

    public void setTabId(int i16) {
        this.f150436e = i16;
    }

    public void setTabTitle(String tabTitle) {
        o.g(tabTitle, "tabTitle");
        TextView textView = this.f150435d;
        if (textView != null) {
            textView.setText(tabTitle);
        } else {
            o.o("tabTitle");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollTab(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f150436e = -1;
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.f45257bp3, this).findViewById(R.id.mck);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f150435d = textView;
        textView.setAlpha(0.5f);
    }
}
