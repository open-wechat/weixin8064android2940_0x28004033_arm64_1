package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.ui.component.UIComponent;
import wq4.em3;

/* loaded from: classes10.dex */
public final class ek extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public em3 f138230d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f138231e;

    /* renamed from: f, reason: collision with root package name */
    public View f138232f;

    /* renamed from: g, reason: collision with root package name */
    public ListScrollPAGView f138233g;

    /* renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.x0 f138234h;

    /* renamed from: i, reason: collision with root package name */
    public s65.v1 f138235i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (this.f138235i != null) {
            ListScrollPAGView listScrollPAGView = this.f138233g;
            boolean z16 = false;
            if (listScrollPAGView != null && listScrollPAGView.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                ListScrollPAGView listScrollPAGView2 = this.f138233g;
                if (listScrollPAGView2 != null) {
                    listScrollPAGView2.n();
                }
                ListScrollPAGView listScrollPAGView3 = this.f138233g;
                if (listScrollPAGView3 != null) {
                    listScrollPAGView3.i(this.f138235i);
                }
            }
        }
        this.f138233g = null;
        this.f138235i = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.f138234h);
        this.f138234h = null;
    }
}
