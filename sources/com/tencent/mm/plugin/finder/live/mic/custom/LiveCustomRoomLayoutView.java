package com.tencent.mm.plugin.finder.live.mic.custom;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r92.d;
import r92.f;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\b\u0013\u0010\u0016J\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/mic/custom/LiveCustomRoomLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lr92/f;", "Lr92/d;", "Ll92/a;", "adapter", "Loh5/f0;", "setAdapter", "getAdapter", "", "visibility", "setVisibility", "", "alpha", "setAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveCustomRoomLayoutView extends ConstraintLayout implements f {

    /* renamed from: v, reason: collision with root package name */
    public final String f105818v;

    /* renamed from: w, reason: collision with root package name */
    public d f105819w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCustomRoomLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f105818v = "LiveVoiceRoomLayoutView_" + hashCode();
    }

    /* renamed from: getAdapter, reason: from getter */
    public final d getF105819w() {
        return this.f105819w;
    }

    public void setAdapter(d adapter) {
        o.g(adapter, "adapter");
        this.f105819w = adapter;
        adapter.f343552a = this;
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        super.setAlpha(f16);
        m2.j(this.f105818v, "setAlpha alpha: " + f16, null);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        m2.j(this.f105818v, "setVisibility visibility: " + i16, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCustomRoomLayoutView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105818v = "LiveVoiceRoomLayoutView_" + hashCode();
    }
}
