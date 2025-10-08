package y62;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.xy;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class dy extends d72.b implements d72.e, h72.v {

    /* renamed from: m, reason: collision with root package name */
    public final String f430494m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f430495n;

    /* renamed from: o, reason: collision with root package name */
    public View f430496o;

    /* renamed from: p, reason: collision with root package name */
    public d72.c0 f430497p;

    /* renamed from: q, reason: collision with root package name */
    public xy f430498q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430494m = "Finder.VisitorDefinitionController";
        this.f430495n = oh5.h.a(zx.f432382d);
    }

    @Override // h72.v
    public void J() throws JSONException, Resources.NotFoundException {
        P3("onConnectSucc", true);
    }

    public final vh0.r N3() {
        Object next;
        List list = ((zd2.d4) business(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) business(zd2.v0.class)).k5())) {
                    break;
                }
            }
        }
        return xy.f113660f.c(next != null);
    }

    public final void O3(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.Q1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void P3(String str, boolean z16) throws JSONException, Resources.NotFoundException {
        TextView textView;
        String string;
        String str2;
        xy xyVar = this.f430498q;
        if (xyVar != null) {
            xyVar.a(z16);
        }
        View view = this.f430496o;
        if (view == null || (textView = (TextView) view.findViewById(R.id.fp8)) == null) {
            return;
        }
        com.tencent.mm.ui.sj.a(textView);
        textView.setTextSize(1, 14.0f);
        vh0.r rVarN3 = N3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f430494m, str + " videoDefinitionResult:" + rVarN3 + '!', null);
        if (rVarN3 == null || (string = rVarN3.f381744c) == null) {
            string = textView.getResources().getString(R.string.dx6);
        }
        textView.setText(string);
        View rootView = textView.getRootView();
        if (rootView == null) {
            return;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object[] objArr = new Object[1];
        vh0.r rVarN32 = N3();
        if (rVarN32 == null || (str2 = rVarN32.f381744c) == null) {
            str2 = "";
        }
        objArr[0] = str2;
        rootView.setContentDescription(context.getString(R.string.los, objArr));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws Resources.NotFoundException {
        boolean z16;
        String str;
        TextView textView;
        String string;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        boolean zBooleanValue = ((Boolean) ((oh5.n) this.f430495n).getValue()).booleanValue();
        String str2 = this.f430494m;
        if (zBooleanValue && I3()) {
            vh0.r rVarN3 = N3();
            String str3 = rVarN3 != null ? rVarN3.f381744c : null;
            if ((str3 == null || str3.length() == 0) || !xy.f113660f.a()) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "showLevel:" + rVarN3 + ", and not contain video level!", null);
                z16 = false;
            } else {
                z16 = true;
            }
        } else {
            z16 = false;
        }
        if (!z16) {
            d72.c0 c0Var = this.f430497p;
            if (c0Var != null) {
                c0Var.c(8);
                return;
            }
            return;
        }
        View viewF3 = F3(R.id.fp7);
        this.f430496o = viewF3;
        if (viewF3 != null && (textView = (TextView) viewF3.findViewById(R.id.fp8)) != null) {
            com.tencent.mm.ui.sj.a(textView);
            textView.setTextSize(1, 14.0f);
            vh0.r rVarN32 = N3();
            if (rVarN32 == null || (string = rVarN32.f381744c) == null) {
                string = textView.getResources().getString(R.string.dx6);
            }
            textView.setText(string);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onViewMount videoDefinitionResult:" + rVarN32 + '!', null);
        }
        View view = this.f430496o;
        if (view != null) {
            view.setOnClickListener(new ay(this));
        }
        View view2 = this.f430496o;
        if (view2 != null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Object[] objArr = new Object[1];
            vh0.r rVarN33 = N3();
            if (rVarN33 == null || (str = rVarN33.f381744c) == null) {
                str = "";
            }
            objArr[0] = str;
            view2.setContentDescription(context.getString(R.string.los, objArr));
        }
        View view3 = this.f430496o;
        d72.c0 c0Var2 = view3 != null ? new d72.c0(view3, this) : null;
        this.f430497p = c0Var2;
        this.f208505i = new cy(this);
        if (c0Var2 != null) {
            c0Var2.c(0);
        }
        O3(1);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        xy xyVar = this.f430498q;
        if (xyVar != null) {
            xyVar.f113665e = false;
            xyVar.f113664d = null;
            xyVar.f113663c = null;
        }
        this.f430498q = null;
        this.f430496o = null;
        d72.c0 c0Var = this.f430497p;
        if (c0Var != null) {
            c0Var.c(8);
        }
        this.f430497p = null;
    }

    @Override // h72.v
    public void v3(int i16, Bundle bundle) throws JSONException, Resources.NotFoundException {
        if (i16 == 22) {
            P3("SwitchSucc", true);
        } else if (i16 == 23) {
            P3("SwitchFail", false);
        }
    }
}
