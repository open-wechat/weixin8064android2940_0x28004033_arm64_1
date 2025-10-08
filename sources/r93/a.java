package r93;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.appbrand.api.ParcelableMultiTaskData;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentActivity;
import j11.w0;
import java.io.IOException;
import wq4.dg4;
import wq4.r30;
import wq4.s7;
import wq4.yf4;

/* loaded from: classes6.dex */
public class a extends h93.h {
    public a(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo multiTaskInfo, yf4 yf4Var, Object obj) {
        s7 s7Var = new s7();
        try {
            s7Var.parseFrom(multiTaskInfo.field_data);
        } catch (IOException e16) {
            m2.n("MicroMsg.AppBrandMultiTaskUIC", e16, "onMultiTaskItemClick exception:%s", e16.getMessage());
        }
        vo3.a aVar = null;
        if (obj instanceof MultiTaskInfo) {
            MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) obj;
            if (TextUtils.equals(multiTaskInfo.field_id, multiTaskInfo2.field_id) && multiTaskInfo.field_type == multiTaskInfo2.field_type) {
                c cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(getActivity());
                if (cVarDa != null) {
                    ((MultiTaskUIC) cVarDa).Y3(true);
                    return;
                } else {
                    m2.e("MicroMsg.AppBrandMultiTaskUIC", "not find IMultiTaskUIC", null);
                    return;
                }
            }
        } else {
            m2.s("MicroMsg.AppBrandMultiTaskUIC", "extra instanceof MultiTaskInfo fail.", null);
        }
        ParcelableMultiTaskData parcelableMultiTaskData = new ParcelableMultiTaskData();
        r30 r30Var = new r30();
        parcelableMultiTaskData.f70639d = r30Var;
        r30Var.set(3, com.tencent.mm.app.z.f51272c);
        parcelableMultiTaskData.f70639d.set(0, yf4Var);
        if (view != null) {
            z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
            Context context = view.getContext();
            ((y80.e) eVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (context instanceof UIComponentActivity) {
                aVar = (vo3.a) d05.z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
            }
            if (aVar != null) {
                dg4 dg4Var = (dg4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).aa(view.getContext(), 5);
                if (dg4Var instanceof dg4) {
                    parcelableMultiTaskData.f70639d.set(1, dg4Var.getString(0));
                }
            }
        }
        w0 w0Var = new w0();
        w0Var.f275950a = s7Var.getString(1);
        w0Var.f275952b = s7Var.getString(0);
        w0Var.f275954c = s7Var.getInteger(2);
        m2.j("MicroMsg.AppBrandMultiTaskUIC", "onMultiTaskItemClick username:%s,appid:%s,versionType:%d", s7Var.getString(1), s7Var.getString(0), Integer.valueOf(s7Var.getInteger(2)));
        w0Var.N = parcelableMultiTaskData;
        w0Var.f275967k = 1187;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.activity, w0Var);
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 1;
    }

    @Override // h93.b
    public void G4(kt4.c cVar) {
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260155e;
    }

    @Override // h93.b
    public boolean e6(MultiTaskInfo multiTaskInfo, MultiTaskInfo multiTaskInfo2) {
        return (multiTaskInfo2 != null && TextUtils.equals(multiTaskInfo2.field_id, multiTaskInfo.field_id) && multiTaskInfo.field_type == multiTaskInfo2.field_type) ? false : true;
    }

    public a(Fragment fragment) {
        super(fragment);
    }
}
