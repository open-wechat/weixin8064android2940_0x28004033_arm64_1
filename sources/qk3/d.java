package qk3;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.plugin.webview.core.c3;
import i80.v;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import xb0.v3;
import yb0.d3;
import yb0.m2;

/* loaded from: classes6.dex */
public final class d implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f337766d;

    public d(h hVar) {
        this.f337766d = hVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        h hVar = this.f337766d;
        hVar.getClass();
        d3 d3Var = (d3) n0.c(d3.class);
        pk3.f fVar = pk3.f.f327994b;
        ((v3) d3Var).getClass();
        ArrayList arrayList = (ArrayList) gj4.d3.f247365b;
        if (arrayList.contains(fVar)) {
            arrayList.remove(fVar);
            arrayList.size();
        }
        BoxWebView boxWebView = hVar.f337781t;
        if (boxWebView != null) {
            boxWebView.destroy();
        }
        hVar.f337781t = null;
        m2 m2Var = hVar.f337772h;
        if (m2Var != null) {
            ((c3) m2Var).D0();
        }
        Context context = hVar.f337771g;
        if (context == null) {
            o.o("mContext");
            throw null;
        }
        int iHashCode = context.hashCode();
        Map map = ok3.a.f320348a;
        if (map != null) {
            v vVar = (v) ((ConcurrentHashMap) map).get(Integer.valueOf(iHashCode));
            if (vVar != null) {
                vVar.f268240j = null;
                vVar.f268235e = "";
            }
            ((ConcurrentHashMap) ok3.a.f320348a).clear();
            ok3.a.f320348a = null;
        }
        hVar.f337775n = null;
    }
}
