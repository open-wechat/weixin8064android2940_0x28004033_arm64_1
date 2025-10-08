package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.InitEndEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class q0 extends yp4.b {

    /* renamed from: m, reason: collision with root package name */
    public TextView f194661m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f194662n;

    /* renamed from: o, reason: collision with root package name */
    public View f194663o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f194664p;

    /* renamed from: q, reason: collision with root package name */
    public IListener f194665q;

    public q0(Context context) {
        super(context);
        this.f194663o = null;
        this.f194664p = false;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<InitEndEvent> iListener = new IListener<InitEndEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.banner.TryNewInitBanner$1
            {
                this.__eventId = -1671484961;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = ((InitEndEvent) iEvent).f51788g.f213994a;
                q0 q0Var = this.f194590d;
                if (z16) {
                    q0Var.f194664p = false;
                    q0Var.j();
                } else {
                    m2.j("MicroMsg.TryNewInitBanner", "summerinit onSceneEnd -1 show tryNewInitBanner[%s]", q0Var);
                    q0Var.f194664p = true;
                    q0Var.j();
                }
                return false;
            }
        };
        this.f194665q = iListener;
        iListener.alive();
    }

    @Override // yp4.b
    public void a() {
        this.f194665q.dead();
    }

    @Override // yp4.b
    public int c() {
        return R.layout.d2e;
    }

    @Override // yp4.b
    public void i(View view) {
        if (view != null) {
            this.f194663o = view.findViewById(R.id.ody);
            this.f194661m = (TextView) view.findViewById(R.id.odw);
            this.f194662n = (ImageView) view.findViewById(R.id.odx);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    @Override // yp4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.banner.q0.j():boolean");
    }

    @Override // yp4.b
    public void l(int i16) {
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.TryNewInitBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        View view = this.f194663o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/TryNewInitBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/TryNewInitBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
