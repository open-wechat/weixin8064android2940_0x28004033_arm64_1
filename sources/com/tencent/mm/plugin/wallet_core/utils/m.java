package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BankcardLogoReadyEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class m {

    /* renamed from: a */
    public ArrayList f170890a = new ArrayList();

    /* renamed from: b */
    public final ReentrantLock f170891b = new ReentrantLock();

    /* renamed from: c */
    public final IListener f170892c;

    /* renamed from: d */
    public LinkedList f170893d;

    /* renamed from: e */
    public LinkedList f170894e;

    public m() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<BankcardLogoReadyEvent> iListener = new IListener<BankcardLogoReadyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.utils.BankcardLogoHelper$1
            {
                this.__eventId = 585646942;
            }

            /* JADX WARN: Code restructure failed: missing block: B:53:0x0115, code lost:
            
                r1.unlock();
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x0118, code lost:
            
                return true;
             */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
                /*
                    Method dump skipped, instructions count: 282
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.utils.BankcardLogoHelper$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f170892c = iListener;
        iListener.alive();
    }

    public void a() {
        this.f170892c.dead();
        ArrayList arrayList = this.f170890a;
        if (arrayList != null) {
            arrayList.clear();
            this.f170890a = null;
        }
    }

    public boolean b(Context context, Bankcard bankcard) {
        rf4.k kVarC = nt0.w1.J() ? uf4.b.c(context, bankcard.field_bankName, false) : uf4.b.c(context, bankcard.field_bankcardType, bankcard.L0());
        return (kVarC == null || kVarC.f345055g) ? false : true;
    }

    public void c(Context context, List list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        int size = list.size();
        this.f170893d = new LinkedList();
        for (int i16 = 0; i16 < size; i16++) {
            Bankcard bankcard = (Bankcard) list.get(i16);
            if (bankcard.E0()) {
                m2.j("MicroMsg.BankcardLogoHelper", "ignore balance", null);
            } else if (!b(context, bankcard)) {
                m2.j("MicroMsg.BankcardLogoHelper", bankcard.field_bankcardType + "'s url is null or need update", null);
                this.f170893d.add(bankcard.field_bankcardType);
            }
        }
        if (this.f170893d.size() <= 0) {
            m2.j("MicroMsg.BankcardLogoHelper", "use cache bankcard logo data", null);
            new BankcardLogoReadyEvent().e();
            return;
        }
        m2.j("MicroMsg.BankcardLogoHelper", "doScene to get bankcard logo", null);
        jf4.f fVar = new jf4.f(this.f170893d);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1650, new e(this, context));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(fVar);
    }

    public void d(Context context, Bankcard bankcard, ImageView imageView, View view, ImageView imageView2, TextView textView) {
        l lVar = new l();
        lVar.f170886m = false;
        lVar.f170880d = bankcard;
        if (imageView != null) {
            imageView.setTag(R.id.pbo, bankcard.field_bankcardType);
            lVar.f170881e = new WeakReference(imageView);
        }
        if (view != null) {
            lVar.f170882f = new WeakReference(view);
        }
        if (imageView2 != null) {
            lVar.f170883g = new WeakReference(imageView2);
        }
        if (textView != null) {
            lVar.f170884h = new WeakReference(textView);
        }
        this.f170890a.add(lVar);
        String str = nt0.w1.J() ? bankcard.field_bankName : bankcard.field_bankcardType;
        LinkedList linkedList = this.f170893d;
        if (linkedList != null && linkedList.contains(str)) {
            m2.j("MicroMsg.BankcardLogoHelper", "waiting resp:" + str, null);
        } else {
            if (b(context, bankcard)) {
                new BankcardLogoReadyEvent().e();
                return;
            }
            if (this.f170894e == null) {
                this.f170894e = new LinkedList();
            }
            this.f170894e.add(bankcard);
            if (this.f170893d == null) {
                c(context, this.f170894e);
            }
        }
    }

    public void e(Context context, Bankcard bankcard, ImageView imageView) {
        d(context, bankcard, imageView, null, null, null);
    }

    public void f(Bankcard bankcard, ImageView imageView) {
        WeakReference weakReference;
        l lVar = new l();
        lVar.f170880d = bankcard;
        if (imageView != null) {
            imageView.setTag(R.id.pbo, bankcard.field_bankcardType);
            lVar.f170881e = new WeakReference(imageView);
        }
        rf4.k kVar = bankcard.T2;
        if (kVar == null || (weakReference = lVar.f170881e) == null || weakReference.get() == null) {
            m2.e("MicroMsg.BankcardLogoHelper", "bankUrls == null", null);
            return;
        }
        ImageView imageView2 = (ImageView) lVar.f170881e.get();
        if (x8.K0(kVar.f345049a)) {
            m2.e("MicroMsg.BankcardLogoHelper", "bankcard logoUrl == null", null);
            return;
        }
        lVar.f170885i = kVar.f345049a;
        lVar.f170886m = true;
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        xf4.c1 c1Var = new xf4.c1(kVar.f345049a);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(c1Var);
        if (bitmapD != null) {
            imageView2.setImageBitmap(bitmapD);
        }
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(lVar);
    }
}
