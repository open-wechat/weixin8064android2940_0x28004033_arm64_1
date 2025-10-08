package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;
import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class o3 extends w3 {

    /* renamed from: e, reason: collision with root package name */
    public final w3 f177312e = new w3();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t3 f177313f;

    public o3(t3 t3Var) {
        this.f177313f = t3Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void H7(boolean z16) {
        e().H7(z16);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void J1() {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        gj4.m mVar = this.f177313f.f177374g;
        if (mVar == null || (q3Var = mVar.f247428f) == null) {
            return;
        }
        q3Var.post(new gj4.r0(mVar));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void L1(String str) {
        e().L1(str);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void R2(String str, String str2, int i16, int i17) {
        e().R2(str, str2, i16, i17);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void Ta() {
        LinkedList linkedList;
        gj4.m mVar = this.f177313f.f177374g;
        if (mVar == null || (linkedList = mVar.f247427e) == null) {
            return;
        }
        linkedList.clear();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean U2(int i16) {
        return e().U2(i16);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void Wc(int i16, Bundle bundle) {
        e().Wc(i16, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void Y2(String str, String str2) {
        e().Y2(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public String Y5() {
        return this.f177313f.f177382o;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean Ze(com.tencent.mm.plugin.webview.stub.h hVar) {
        t3 t3Var = this.f177313f;
        if (t3Var.f177369b == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "onSceneEnd, instance hashcode = " + t3Var.f177369b.hashCode(), null);
        t3Var.f177370c.post(new d3(this, hVar.getType(), hVar.mf(), hVar.getErrCode(), hVar.getErrMsg(), hVar.getData()));
        return e().Ze(hVar);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        e().b(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public Bundle b6(String str, String str2) {
        return e().b6(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWebViewClient", "callback, actionCode = " + i16, null);
        t3 t3Var = this.f177313f;
        if (i16 != 90) {
            if (i16 == 2008) {
                HashMap map = new HashMap();
                map.put(gl.d4.COL_LOCALID, bundle.getString(gl.d4.COL_LOCALID));
                map.put("err_msg", bundle.getString("recordResult"));
                t3Var.f177370c.post(new w2(this, map));
            } else if (i16 == 2010) {
                t3Var.f177370c.post(new n3(this, bundle.getString("webview_jssdk_file_item_local_id"), bundle.getInt("webview_jssdk_file_item_progreess")));
            } else if (i16 == 1002) {
                t3Var.f177370c.post(new f3(this, bundle));
            } else if (i16 != 1003) {
                switch (i16) {
                    case 1006:
                        if (t3Var.f177374g != null) {
                            t3Var.f177370c.post(new x2(this, bundle));
                            break;
                        }
                        break;
                    case 1007:
                        t3Var.f177370c.post(new i3(this, bundle.getString("download_manager_appid", ""), bundle.getLong("download_manager_downloadid"), bundle.getInt("download_manager_progress"), bundle.getFloat("download_manager_progress_float")));
                        break;
                    case 1008:
                        t3Var.f177370c.post(new h3(this, bundle));
                        break;
                    default:
                        switch (i16) {
                            case 2002:
                                HashMap map2 = new HashMap();
                                map2.put("err_msg", bundle.getString("playResult"));
                                map2.put(gl.d4.COL_LOCALID, bundle.getString(gl.d4.COL_LOCALID));
                                t3Var.f177370c.post(new v2(this, map2));
                                break;
                            case 2003:
                                t3Var.f177370c.post(new j3(this, bundle.getString("webview_jssdk_file_item_local_id"), bundle.getInt("webview_jssdk_file_item_progreess")));
                                break;
                            case 2004:
                                t3Var.f177370c.post(new k3(this, bundle.getString("webview_jssdk_file_item_local_id"), bundle.getInt("webview_jssdk_file_item_progreess")));
                                break;
                            case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                                t3Var.f177370c.post(new l3(this, bundle.getString("webview_jssdk_file_item_local_id"), bundle.getInt("webview_jssdk_file_item_progreess")));
                                break;
                            case TXLiveConstants.PLAY_EVT_PLAY_END /* 2006 */:
                                t3Var.f177370c.post(new m3(this, bundle.getString("webview_jssdk_file_item_local_id"), bundle.getInt("webview_jssdk_file_item_progreess")));
                                break;
                            default:
                                switch (i16) {
                                    case 121000:
                                        if (!((vg0.c) rg0.j1.p().a()).a() && t3Var.f177374g != null) {
                                            t3Var.f177370c.post(new z2(this, bundle));
                                            break;
                                        }
                                        break;
                                    case 121001:
                                        if (!((vg0.c) rg0.j1.p().a()).a() && t3Var.f177374g != null) {
                                            t3Var.f177370c.post(new a3(this, bundle));
                                            break;
                                        }
                                        break;
                                    case 121002:
                                        if (!((vg0.c) rg0.j1.p().a()).a() && t3Var.f177374g != null) {
                                            t3Var.f177370c.post(new b3(this, bundle));
                                            break;
                                        }
                                        break;
                                    case 121003:
                                        if (t3Var.f177374g != null) {
                                            t3Var.f177370c.post(new c3(this, bundle));
                                            break;
                                        }
                                        break;
                                    default:
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "undefine action code!!!", null);
                                        break;
                                }
                        }
                }
            } else {
                t3Var.f177370c.post(new g3(this, bundle));
            }
        } else if (t3Var.f177374g != null) {
            t3Var.f177370c.post(new y2(this, bundle));
        }
        e().callback(i16, bundle);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void d9(boolean z16) {
        e().d9(z16);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void dd(Bundle bundle) {
        e().dd(bundle);
    }

    public final w3 e() {
        w3 w3VarH = this.f177313f.H();
        return w3VarH == null ? this.f177312e : w3VarH;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        return e().f1(i16, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        return this.f177313f.F();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void ob(String str, String str2) {
        e().ob(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        t3 t3Var = this.f177313f;
        if (t3Var.f177374g == null) {
            return false;
        }
        t3Var.f177370c.post(new e3(this, str, str2, bundle, z16));
        e().rh(str, str2, bundle, z16);
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public String v9() {
        return e().v9();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void z4(boolean z16) {
        e().z4(z16);
    }
}
