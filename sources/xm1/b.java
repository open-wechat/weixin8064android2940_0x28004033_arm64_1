package xm1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScreenCastEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;
import xm1.b;

/* loaded from: classes7.dex */
public final class b extends yp4.b {

    /* renamed from: m */
    public final Context f424795m;

    /* renamed from: n */
    public View f424796n;

    /* renamed from: o */
    public IListener f424797o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        o.g(context, "context");
        this.f424795m = context;
        final b0 b0Var = b0.f50648d;
        IListener<ScreenCastEvent> iListener = new IListener<ScreenCastEvent>(b0Var) { // from class: com.tencent.mm.plugin.cast.banner.ScreenCastBanner$_initialize$1
            {
                this.__eventId = 949107551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScreenCastEvent event = (ScreenCastEvent) iEvent;
                o.g(event, "event");
                boolean z16 = event.f52088g.f212862a;
                b bVar = this.f90098d;
                if (z16) {
                    bVar.g();
                    bVar.l(0);
                } else {
                    bVar.l(8);
                }
                return false;
            }
        };
        this.f424797o = iListener;
        iListener.alive();
    }

    @Override // yp4.b
    public void a() {
        IListener iListener = this.f424797o;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // yp4.b
    public int c() {
        return R.layout.rn;
    }

    @Override // yp4.b
    public int d() {
        return 5;
    }

    @Override // yp4.b
    public void i(View view) {
        if (view != null) {
            this.f424796n = view.findViewById(R.id.bd8);
            view.setOnClickListener(a.f424794d);
        }
        l(8);
    }

    @Override // yp4.b
    public void l(int i16) {
        super.l(i16);
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.ScreenCastBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        View viewFindViewById = this.f438413h.findViewById(R.id.bd8);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/cast/banner/ScreenCastBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/cast/banner/ScreenCastBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
