package com.tencent.mm.ui.media.base.image;

import a53.q;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k43.k;
import kotlin.jvm.internal.o;
import l43.t;
import oh5.l;
import q43.f;
import tw4.g4;
import v80.q2;
import w80.f2;
import w80.g2;
import w80.n2;
import wq4.jg3;
import x15.b;
import z43.a;
import z43.c;
import z43.d;
import z43.h;
import zx4.m0;
import zx4.v;
import zx4.y0;

/* loaded from: classes3.dex */
public class BaseQRCodeScanComponent extends k implements a, f2 {

    /* renamed from: d, reason: collision with root package name */
    public c f195976d;

    /* renamed from: e, reason: collision with root package name */
    public g2 f195977e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f195978f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f195979g;

    /* renamed from: h, reason: collision with root package name */
    public final BaseQRCodeScanComponent$scanResultEventListener$1 f195980h;

    /* renamed from: i, reason: collision with root package name */
    public final m0 f195981i;

    /* renamed from: m, reason: collision with root package name */
    public String f195982m;

    /* renamed from: n, reason: collision with root package name */
    public final v f195983n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent$scanResultEventListener$1] */
    public BaseQRCodeScanComponent(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f195979g = new HashMap();
        final b0 b0Var = b0.f50648d;
        this.f195980h = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent$scanResultEventListener$1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent event = (RecogQBarOfImageFileResultEvent) iEvent;
                o.g(event, "event");
                String str = event.f52010g.f212846a;
                if (str == null) {
                    str = "";
                }
                BaseQRCodeScanComponent baseQRCodeScanComponent = this.f195984d;
                d dVarK3 = BaseQRCodeScanComponent.K3(baseQRCodeScanComponent, event);
                if (dVarK3 == null) {
                    m2.j("MediaGallery.DefaultQRCodeScanComponent", "qrCode scan failed. rawPath: ".concat(str), null);
                    return false;
                }
                ((HashMap) baseQRCodeScanComponent.f195979g).put(str, dVarK3);
                return false;
            }
        };
        this.f195981i = new m0(activity, true, "");
        this.f195982m = "";
        this.f195983n = new b(activity, this);
    }

    public static final d K3(BaseQRCodeScanComponent baseQRCodeScanComponent, RecogQBarOfImageFileResultEvent event) {
        View view;
        c cVar;
        Matrix matrixA;
        c cVar2 = baseQRCodeScanComponent.f195976d;
        if (cVar2 == null || (view = cVar2.getView()) == null || (cVar = baseQRCodeScanComponent.f195976d) == null || (matrixA = cVar.a()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        o.g(event, "event");
        arrayList.clear();
        ArrayList arrayListA = i6.f181266a.a(event);
        l lVarA = com.tencent.mm.plugin.scanner.b0.a(baseQRCodeScanComponent.getContext(), view, arrayListA, 0);
        return new d(event, arrayListA, (ArrayList) lVarA.f319907d, (ArrayList) lVarA.f319908e, matrixA, null, 32, null);
    }

    @Override // w80.f2
    public void B(String str, jg3 jg3Var) {
        i1 i1Var;
        WeakReference weakReference = this.f195978f;
        if (weakReference == null || (i1Var = (i1) weakReference.get()) == null || !i1Var.i()) {
            return;
        }
        i1Var.u();
    }

    @Override // z43.a
    public void F1(c cVar) {
        this.f195976d = cVar;
    }

    public y0 L3(d scanResult) {
        o.g(scanResult, "scanResult");
        y0 y0Var = new y0();
        y0Var.a(scanResult.f441920a);
        return y0Var;
    }

    @Override // z43.a
    public void X1(l43.k mediaInfo, Bitmap bitmap, h hVar) {
        o.g(mediaInfo, "mediaInfo");
        o.g(bitmap, "bitmap");
        f fVarE = mediaInfo.e();
        if (fVarE == null) {
            m2.e("MediaGallery.DefaultQRCodeScanComponent", "scan failed, loadParam null, mediaId: " + mediaInfo.getId(), null);
            return;
        }
        String strC = fVarE.c();
        c cVar = this.f195976d;
        View view = cVar != null ? cVar.getView() : null;
        c cVar2 = this.f195976d;
        if (cVar2 != null) {
            cVar2.a();
        }
        this.f195981i.g(view, -1L, "", strC, bitmap, true, 2, true, new x15.d(view, this, fVarE, strC, mediaInfo, hVar));
    }

    @Override // z43.a
    public void cancel() {
        g2 g2Var = this.f195977e;
        if (g2Var != null) {
            ((ScanCodeSheetItemLogic) g2Var).n();
        }
    }

    @Override // z43.a
    public void e3(d scanResult, ImageQBarDataBean selectInfo, boolean z16) {
        o.g(scanResult, "scanResult");
        o.g(selectInfo, "selectInfo");
        String codeString = selectInfo.f149281d;
        o.f(codeString, "codeString");
        this.f195982m = codeString;
        m2.j("MediaGallery.DefaultQRCodeScanComponent", "select codeString " + this.f195982m, null);
        y0 y0VarL3 = L3(scanResult);
        if (y0VarL3 == null) {
            return;
        }
        this.f195981i.b(y0VarL3, selectInfo, this.f195983n);
    }

    @Override // z43.a
    public c k2() {
        return this.f195976d;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        n2 n2Var = (n2) n0.c(n2.class);
        Context context = a3.f181960a;
        AppCompatActivity activity = getActivity();
        ((q2) n2Var).getClass();
        this.f195977e = new ScanCodeSheetItemLogic(context, this, activity);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
        this.f195981i.f();
    }

    @Override // z43.a
    public void q1(l43.k info, i1 i1Var, g4 g4Var) {
        f fVarE;
        List list;
        o.g(info, "info");
        if (g4Var == null || (fVarE = info.e()) == null || info.getType() != t.f295717e) {
            return;
        }
        d dVar = (d) ((HashMap) this.f195979g).get(fVarE.c());
        if (dVar == null || (list = dVar.f441922c) == null) {
            return;
        }
        g2 g2Var = this.f195977e;
        if (g2Var != null) {
            ArrayList arrayList = new ArrayList(list);
            q qVar = q.f1250e;
            ((ScanCodeSheetItemLogic) g2Var).e(arrayList, null, i1Var, g4Var, 3);
        }
        if (list.size() == 1) {
            ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) list.get(0);
            if (i1Var != null) {
                WeakReference weakReference = this.f195978f;
                if (o.b(weakReference != null ? (i1) weakReference.get() : null, i1Var)) {
                    return;
                }
                this.f195978f = new WeakReference(i1Var);
                g2 g2Var2 = this.f195977e;
                if (g2Var2 != null) {
                    ((ScanCodeSheetItemLogic) g2Var2).h(imageQBarDataBean.f149282e, imageQBarDataBean.f149281d);
                }
            }
        }
    }

    @Override // z43.a
    public void w2(String imgPath) {
        o.g(imgPath, "imgPath");
        if (((HashMap) this.f195979g).containsKey(imgPath)) {
            return;
        }
        c cVar = this.f195976d;
        View view = cVar != null ? cVar.getView() : null;
        c cVar2 = this.f195976d;
        if (cVar2 != null) {
            cVar2.a();
        }
        this.f195981i.g(view, -1L, "", imgPath, null, true, 2, true, new x15.c(view, this, imgPath));
    }
}
