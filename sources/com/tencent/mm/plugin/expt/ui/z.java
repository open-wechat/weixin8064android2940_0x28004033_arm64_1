package com.tencent.mm.plugin.expt.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartMonitorKVEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class z extends yp4.b {

    /* renamed from: m */
    public View f94315m;

    /* renamed from: n */
    public View f94316n;

    /* renamed from: o */
    public TextView f94317o;

    /* renamed from: p */
    public final IListener f94318p;

    public z(Context context) {
        super(context);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<StartMonitorKVEvent> iListener = new IListener<StartMonitorKVEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.ui.ExptReportBanner$4
            {
                this.__eventId = -337129945;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StartMonitorKVEvent startMonitorKVEvent = (StartMonitorKVEvent) iEvent;
                z zVar = this.f94282d;
                m2.j("MicroMsg.ExptReportBanner", "expt report banner callback %s", Integer.valueOf(zVar.hashCode()));
                if (startMonitorKVEvent == null) {
                    return false;
                }
                if (x8.K0(startMonitorKVEvent.f52198g.f213619a)) {
                    x3.h(new y(zVar));
                    return false;
                }
                x3.h(new x(zVar));
                return false;
            }
        };
        this.f94318p = iListener;
        m2.j("MicroMsg.ExptReportBanner", "expt report banner initialize %d", Integer.valueOf(hashCode()));
        iListener.alive();
        if (!x8.K0(ny1.b.aa().f315310d)) {
            x3.h(new x(this));
        } else {
            x3.h(new y(this));
        }
    }

    @Override // yp4.b
    public void a() {
        m2.j("MicroMsg.ExptReportBanner", "expt report banner destroy %d", Integer.valueOf(hashCode()));
        this.f94318p.dead();
    }

    @Override // yp4.b
    public int c() {
        return R.layout.a_n;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f94315m = view.findViewById(R.id.aey);
        this.f94316n = view.findViewById(R.id.af1);
        this.f94317o = (TextView) view.findViewById(R.id.kh1);
        this.f94315m.setOnClickListener(new w(this));
    }
}
