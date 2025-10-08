package hu1;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import tw4.e1;
import wq4.ka;

/* loaded from: classes10.dex */
public final class x implements u0, mq4.k {

    /* renamed from: d */
    public final a f265231d;

    /* renamed from: e */
    public final String f265232e;

    /* renamed from: f */
    public ProgressDialog f265233f;

    /* renamed from: g */
    public du1.f f265234g;

    /* renamed from: h */
    public boolean f265235h;

    public x(a rewardInfo) {
        kotlin.jvm.internal.o.g(rewardInfo, "rewardInfo");
        this.f265231d = rewardInfo;
        this.f265232e = "MicroMsg.MMEmoticonRewardLiteAppLogic";
    }

    public final void a(boolean z16, int i16) {
        di5.p pVar = this.f265231d.f265191g;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z16), Integer.valueOf(i16));
        }
    }

    public final void b(String str) {
        Context context = this.f265231d.f265190f;
        e1.x(context, str, null, context != null ? context.getString(R.string.by_) : null, v.f265229d);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        String string;
        String string2;
        String string3;
        ProgressDialog progressDialog;
        kotlin.jvm.internal.o.g(scene, "scene");
        ProgressDialog progressDialog2 = this.f265233f;
        if ((progressDialog2 != null && progressDialog2.isShowing()) && (progressDialog = this.f265233f) != null) {
            progressDialog.dismiss();
        }
        int type = scene.getType();
        String str2 = this.f265232e;
        if (type != 830) {
            m2.j(str2, "unknown scene. type:%d", Integer.valueOf(type));
            a(false, -1);
            return;
        }
        du1.f fVar = (du1.f) scene;
        a aVar = this.f265231d;
        if (i16 == 0 && i17 == 0) {
            boolean zIsSwitch2InWxAppPay = ((mq4.p) n0.c(mq4.p.class)).isSwitch2InWxAppPay(((ka) fVar.f216065d.f66621b.f66604a).f402997d);
            m2.j(str2, "doEmojiReward, isSwitch2InWxAppPay:%b", Boolean.valueOf(zIsSwitch2InWxAppPay));
            if (zIsSwitch2InWxAppPay) {
                Bundle bundle = new Bundle();
                bundle.putString("prepayId", ((ka) fVar.f216065d.f66621b.f66604a).f402997d);
                bundle.putInt("payScene", 5);
                bundle.putInt("payChannel", 0);
                Context context = aVar.f265190f;
                bundle.putString("customSucTip", context != null ? context.getString(R.string.dtj) : null);
                ((mq4.p) n0.c(mq4.p.class)).startInWxAppPayUseCase(this, bundle);
            } else {
                Context context2 = aVar.f265190f;
                co.a.makeText(context2, context2 != null ? context2.getString(R.string.byf) : null, 0).show();
                a(false, -1);
            }
        } else if (i16 == 4) {
            if (!this.f265235h) {
                this.f265235h = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
            }
            if (i17 == 6) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(408L, 6L, 1L, false);
                if (str != null) {
                    b(str);
                } else {
                    Context context3 = aVar.f265190f;
                    if (context3 != null && (string3 = context3.getString(R.string.bzb)) != null) {
                        b(string3);
                    }
                }
            } else if (i17 == 7) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(408L, 7L, 1L, false);
                if (str != null) {
                    b(str);
                } else {
                    Context context4 = aVar.f265190f;
                    if (context4 != null && (string2 = context4.getString(R.string.bzd)) != null) {
                        b(string2);
                    }
                }
            } else if (i17 == 10) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(408L, 5L, 1L, false);
                if (str != null) {
                    b(str);
                } else {
                    Context context5 = aVar.f265190f;
                    if (context5 != null && (string = context5.getString(R.string.bzc)) != null) {
                        b(string);
                    }
                }
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(408L, 8L, 1L, false);
                Context context6 = aVar.f265190f;
                co.a.makeText(context6, context6 != null ? context6.getString(R.string.byf) : null, 0).show();
            }
            a(false, -1);
        } else {
            if (!this.f265235h) {
                this.f265235h = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12738, aVar.f265185a, Integer.valueOf(aVar.f265188d), Integer.valueOf(aVar.f265189e), 2);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(408L, 8L, 1L, false);
            Context context7 = aVar.f265190f;
            co.a.makeText(context7, context7 != null ? context7.getString(R.string.byf) : null, 0).show();
            a(false, -1);
        }
        j1.n().f345592b.s(830, this);
    }
}
