package com.tencent.mm.plugin.emoji.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3TopicUI;
import com.tencent.mm.pluginsdk.ui.emoji.StoreBannerEmojiView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.wxmm.v2helper;
import dl.u4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import tw4.j5;
import tw4.k5;
import tw4.l5;
import wq4.gg0;
import wq4.nh5;
import wq4.of0;
import wq4.rf0;
import wq4.v53;

/* loaded from: classes10.dex */
public abstract class BaseEmojiStoreUI extends EmojiBaseActivity implements AdapterView.OnItemClickListener, com.tencent.mm.modelbase.u0, ht4.o0, l5, AbsListView.OnScrollListener, k5, j5, com.tencent.mm.plugin.emoji.model.s0, s70.e, com.tencent.mm.plugin.emoji.model.t0 {
    public static Map I;
    public com.tencent.mm.plugin.emoji.model.u0 A;
    public IListener B;
    public du1.l E;

    /* renamed from: g */
    public EmojiStoreVpHeader f92274g;

    /* renamed from: h */
    public View f92275h;

    /* renamed from: i */
    public StoreBannerEmojiView f92276i;

    /* renamed from: m */
    public ListView f92277m;

    /* renamed from: n */
    public pt1.b f92278n;

    /* renamed from: o */
    public MMPullDownView f92279o;

    /* renamed from: p */
    public View f92280p;

    /* renamed from: q */
    public TextView f92281q;

    /* renamed from: t */
    public boolean f92284t;

    /* renamed from: u */
    public View f92285u;

    /* renamed from: v */
    public byte[] f92286v;

    /* renamed from: w */
    public ProgressDialog f92287w;

    /* renamed from: x */
    public du1.t f92288x;

    /* renamed from: y */
    public int f92289y;

    /* renamed from: z */
    public com.tencent.mm.plugin.emoji.model.v f92290z;

    /* renamed from: r */
    public boolean f92282r = false;

    /* renamed from: s */
    public int f92283s = -1;
    public boolean C = true;
    public boolean D = true;
    public boolean F = false;
    public LinkedList G = new LinkedList();
    public LinkedList H = new LinkedList();

    public class EmotionStatusChangeL extends IListener<EmotionStateChangeEvent> {
        public EmotionStatusChangeL() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = 449099204;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            pt1.f fVar;
            u4 u4Var = ((EmotionStateChangeEvent) iEvent).f51454g;
            String str = u4Var.f214206a;
            int i16 = u4Var.f214207b;
            int i17 = u4Var.f214208c;
            BaseEmojiStoreUI baseEmojiStoreUI = BaseEmojiStoreUI.this;
            pt1.b bVar = baseEmojiStoreUI.f92278n;
            if (bVar == null || (fVar = bVar.f330588e) == null) {
                return false;
            }
            if (i16 == 6) {
                baseEmojiStoreUI.i7(str, i17);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "product status:%d", Integer.valueOf(i16));
                baseEmojiStoreUI.j7(str, i16);
            }
            fVar.g(str);
            return false;
        }
    }

    @Override // tw4.l5
    public boolean A6() {
        g7(true, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[onBottomLoadData] startLoadRemoteEmoji.", null);
        return true;
    }

    @Override // tw4.k5
    public boolean E0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void J0(boolean z16) {
        this.f92286v = null;
        this.f92283s = -1;
        g7(z16, false);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity
    public void K6(Message message) {
        v53 v53Var;
        int i16 = message.what;
        if (i16 == 2002) {
            String str = (String) message.obj;
            if (isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[updateLoadingDialog] acitivity is finished.", null);
                return;
            }
            ProgressDialog progressDialog = this.f92287w;
            if (progressDialog != null) {
                progressDialog.setMessage(str);
                return;
            }
            return;
        }
        if (i16 == 20001) {
            ProgressDialog progressDialog2 = this.f92287w;
            if (progressDialog2 == null || !progressDialog2.isShowing()) {
                return;
            }
            this.f92287w.dismiss();
            return;
        }
        if (i16 == 65537 && (v53Var = (v53) message.obj) != null) {
            nh5 nh5Var = v53Var.f412250d;
            if (nh5Var != null) {
                nh5Var.computeSize();
            }
            T6();
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().e().O0(T6(), v53Var);
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity
    public void L6(Message message) {
        String string;
        String string2;
        switch (message.what) {
            case 131074:
                pt1.b bVar = this.f92278n;
                if (bVar != null) {
                    bVar.notifyDataSetChanged();
                    break;
                }
                break;
            case 131075:
                if (this.f92278n != null && message.getData() != null && (string = message.getData().getString("product_id")) != null) {
                    this.f92278n.r(string, message.getData().getInt("progress"));
                    break;
                }
                break;
            case 131076:
                if (this.f92278n != null && message.getData() != null && (string2 = message.getData().getString("product_id")) != null) {
                    this.f92278n.s(string2, message.getData().getInt("status"));
                    break;
                }
                break;
        }
    }

    public void M6(du1.l lVar) {
        i7(lVar.f216099f, 0);
    }

    public void N6(int i16, int i17, String str, du1.t tVar) {
        com.tencent.mm.plugin.emoji.model.v vVarL;
        if (tVar != null) {
            if (tVar.f216141f == T6()) {
                this.f92284t = false;
                View view = this.f92285u;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionList", "(IILjava/lang/String;Lcom/tencent/mm/plugin/emoji/net/NetSceneGetEmotionList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionList", "(IILjava/lang/String;Lcom/tencent/mm/plugin/emoji/net/NetSceneGetEmotionList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                try {
                    vVarL = du1.t.L(tVar.M());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.emoji.BaseEmojiStoreUI", "deal NetGetEmotionList error:%s", e16.toString());
                    vVarL = null;
                }
                if (vVarL != null) {
                    if (i16 == 0 || i16 == 4) {
                        View view2 = this.f92280p;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionList", "(IILjava/lang/String;Lcom/tencent/mm/plugin/emoji/net/NetSceneGetEmotionList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionList", "(IILjava/lang/String;Lcom/tencent/mm/plugin/emoji/net/NetSceneGetEmotionList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.f92282r = false;
                        this.f92286v = tVar.f216148p;
                        if (i17 == 0) {
                            v53 v53VarM = tVar.M();
                            Y6(vVarL, false, true);
                            if (this.f92283s == -1) {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 65537;
                                messageObtain.obj = v53VarM;
                                r rVar = this.f92316e;
                                if (rVar != null) {
                                    rVar.sendMessage(messageObtain);
                                }
                            }
                            this.f92283s = 0;
                            return;
                        }
                        if (i17 == 2) {
                            v53 v53VarM2 = tVar.M();
                            h7(this.f92283s, vVarL, false, false);
                            pt1.c.b(this.f92278n.f330588e, this);
                            if (this.f92283s == -1) {
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 65537;
                                messageObtain2.obj = v53VarM2;
                                r rVar2 = this.f92316e;
                                if (rVar2 != null) {
                                    rVar2.sendMessage(messageObtain2);
                                }
                            }
                            this.f92283s = 2;
                            return;
                        }
                        if (i17 == 3) {
                            h7(this.f92283s, vVarL, false, false);
                            this.f92283s = 1;
                            return;
                        }
                        View view3 = this.f92280p;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionListUnKnow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionListUnKnow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        this.f92282r = true;
                        if (T6() == 7) {
                            this.f92281q.setText(R.string.bzv);
                            return;
                        } else {
                            this.f92281q.setText(R.string.byu);
                            return;
                        }
                    }
                }
                if (this.F) {
                    return;
                }
                View view4 = this.f92280p;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionListErr", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "dealNetGetEmotionListErr", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f92282r = true;
                this.f92281q.setText(R.string.wu);
                return;
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(T6());
        objArr[1] = Integer.valueOf(tVar != null ? tVar.f216141f : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "no some scene type. this ui type:%d callbak type:%d", objArr);
    }

    public void O6(boolean z16, com.tencent.mm.plugin.emoji.model.v vVar, boolean z17, boolean z18) {
        com.tencent.mm.plugin.emoji.model.v vVar2;
        of0 of0Var;
        if (this.f92290z == null || !z16) {
            return;
        }
        if (a7() && (vVar2 = this.f92290z) != null && (of0Var = vVar2.f92225c) != null && of0Var.f406527d != null) {
            LinkedList linkedList = (LinkedList) vVar2.f92226d;
            this.G = linkedList;
            LinkedList linkedList2 = (LinkedList) vVar2.f92227e;
            this.H = linkedList2;
            if (linkedList != null) {
                this.f92274g.d(linkedList, linkedList2);
            } else {
                LinkedList linkedList3 = new LinkedList();
                this.G = linkedList3;
                linkedList3.add(this.f92290z.f92225c);
                this.f92274g.d(this.G, this.H);
            }
        }
        pt1.b bVar = this.f92278n;
        if (bVar != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new pt1.a(bVar, this.f92290z));
        }
        if (this.C) {
            this.C = false;
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI$$a
                @Override // java.lang.Runnable
                public final void run() {
                    BaseEmojiStoreUI baseEmojiStoreUI = this.f92291d;
                    baseEmojiStoreUI.D = false;
                    EmoticonStoreActionStruct emoticonStoreActionStructQ6 = baseEmojiStoreUI.Q6(1, null);
                    if (emoticonStoreActionStructQ6 != null) {
                        emoticonStoreActionStructQ6.k();
                    }
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 500L, false);
        }
    }

    /* renamed from: P6 */
    public abstract int getN();

    public EmoticonStoreActionStruct Q6(int i16, nu1.j jVar) {
        return null;
    }

    /* renamed from: R6 */
    public byte[] getL() {
        return null;
    }

    public int S6(byte[] bArr) {
        return this.f92289y;
    }

    public abstract int T6();

    public abstract int U6();

    public int V6() {
        return 0;
    }

    public void W6(pt1.i iVar, int i16) {
        if (iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "item is null.", null);
            return;
        }
        boolean zG = this.f92278n.g(i16);
        if (iVar.f330602a == pt1.h.cellset) {
            rf0 rf0Var = iVar.f330605d;
            if (rf0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "banner set is null. do nothing", null);
                return;
            } else {
                cu1.m.a(getContext(), rf0Var, false);
                return;
            }
        }
        gg0 gg0Var = iVar.f330603b;
        if (gg0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "summary is null. do nothing", null);
            return;
        }
        String stringExtra = getIntent().getStringExtra("to_talker_name");
        if (!(this instanceof EmojiStoreV3TopicUI)) {
            cu1.m.e(getContext(), gg0Var, false, getN(), iVar.f330607f, iVar.f330606e, stringExtra, U6(), zG);
            return;
        }
        nu1.j jVar = new nu1.j(i16, gg0Var.f399873f, gg0Var, iVar.f330612k);
        cu1.m.c(getContext(), gg0Var, false, getN(), iVar.f330607f, iVar.f330606e, stringExtra, U6(), Q6(4, jVar), zG);
        d7(3, jVar);
    }

    public void X6() {
        pt1.b bVarC7 = c7();
        this.f92278n = bVarC7;
        bVarC7.f330589f = this;
    }

    public void Y6(com.tencent.mm.plugin.emoji.model.v vVar, boolean z16, boolean z17) {
        if (vVar != null && vVar.f92224b.size() > 0) {
            this.F = true;
            View view = this.f92280p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "initData", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "initData", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92282r = false;
        }
        h7(this.f92283s, vVar, z16, z17);
        pt1.c.b(this.f92278n.f330588e, this);
    }

    public void Z6() {
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.ill);
        this.f92279o = mMPullDownView;
        if (mMPullDownView == null) {
            return;
        }
        mMPullDownView.setTopViewVisible(false);
        this.f92279o.setAtTopCallBack(this);
        this.f92279o.setOnBottomLoadDataListener(this);
        this.f92279o.setAtBottomCallBack(this);
        this.f92279o.setBottomViewVisible(false);
        this.f92279o.setIsBottomShowAll(false);
    }

    public boolean a7() {
        return !(this instanceof EmojiPaidUI);
    }

    public boolean b7() {
        return false;
    }

    public abstract pt1.b c7();

    public void d7(int i16, nu1.j jVar) {
    }

    @Override // s70.e
    public void e3(ArrayList arrayList) {
        pt1.b bVar = this.f92278n;
        if (bVar == null) {
            return;
        }
        pt1.c.a(arrayList, bVar.f330588e);
        s sVar = this.f92317f;
        if (sVar != null) {
            sVar.removeMessages(131074);
            this.f92317f.sendEmptyMessage(131074);
        }
    }

    public void e7(du1.t tVar) {
    }

    public void f7() {
        if (isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[showLoadingDialog] acitivity is finished.", null);
        } else {
            this.f92287w = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new c(this));
        }
    }

    public void g7(boolean z16, boolean z17) {
        du1.t tVar;
        this.f92284t = true;
        if (z16) {
            View view = this.f92285u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "startLoadRemoteEmoji", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "startLoadRemoteEmoji", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        byte[] bArr = this.f92286v;
        int iT6 = T6();
        int iS6 = S6(bArr);
        int iV6 = V6();
        if (bArr != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[startLoadRemoteEmoji] request buffer %s", bArr.toString());
            tVar = new du1.t(iT6, bArr, iS6, false);
            if (iT6 == 7) {
                tVar.f216143h = iV6;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[startLoadRemoteEmoji] request buffer is null.", null);
            tVar = new du1.t(iT6, iS6);
            if (iT6 == 7) {
                tVar.f216143h = iV6;
            }
        }
        tVar.f216144i = getL();
        e7(tVar);
        this.f92288x = tVar;
        rg0.j1.n().f345592b.g(this.f92288x);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[startLoadRemoteEmoji] doScene GetEmotionListNetScene", null);
        if (z16 || z17) {
            return;
        }
        f7();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a7q;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h7(int r5, com.tencent.mm.plugin.emoji.model.v r6, boolean r7, boolean r8) {
        /*
            r4 = this;
            r0 = -1
            r1 = 1
            if (r5 == r0) goto L32
            if (r5 == 0) goto L30
            if (r5 == r1) goto L2d
            r0 = 2
            if (r5 == r0) goto Lc
            goto L30
        Lc:
            com.tencent.mm.plugin.emoji.model.v r5 = r4.f92290z
            if (r5 != 0) goto L17
            com.tencent.mm.plugin.emoji.model.v r5 = new com.tencent.mm.plugin.emoji.model.v
            r5.<init>()
            r4.f92290z = r5
        L17:
            if (r6 == 0) goto L34
            com.tencent.mm.plugin.emoji.model.v r5 = r4.f92290z
            int r2 = r6.f92223a
            r5.getClass()
            int r3 = r5.f92223a
            int r3 = r3 + r2
            r5.f92223a = r3
            com.tencent.mm.plugin.emoji.model.v r5 = r4.f92290z
            java.util.List r6 = r6.f92224b
            r5.b(r6, r0)
            goto L34
        L2d:
            r4.f92290z = r6
            goto L34
        L30:
            r1 = 0
            goto L34
        L32:
            r4.f92290z = r6
        L34:
            com.tencent.mm.plugin.emoji.model.v r5 = r4.f92290z
            if (r5 == 0) goto L3b
            r5.a()
        L3b:
            com.tencent.mm.plugin.emoji.model.v r5 = r4.f92290z
            r4.O6(r1, r5, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI.h7(int, com.tencent.mm.plugin.emoji.model.v, boolean, boolean):void");
    }

    public final void i7(String str, int i16) {
        Message messageObtain = Message.obtain();
        messageObtain.getData().putString("product_id", str);
        messageObtain.getData().putInt("progress", i16);
        messageObtain.what = 131075;
        s sVar = this.f92317f;
        if (sVar != null) {
            sVar.sendMessage(messageObtain);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new e(this, null));
        X6();
        View viewFindViewById = findViewById(R.id.dez);
        this.f92280p = viewFindViewById;
        this.f92281q = (TextView) viewFindViewById.findViewById(R.id.df9);
        View viewInflate = getLayoutInflater().inflate(R.layout.a7p, (ViewGroup) null);
        this.f92285u = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "initMoreBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "initMoreBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (a7()) {
            this.f92274g = new EmojiStoreVpHeader(getContext());
        }
        if (b7()) {
            this.f92275h = LayoutInflater.from(this).inflate(R.layout.a8s, (ViewGroup) null);
            int i16 = EmojiStoreVpHeader.a(getContext())[0];
            this.f92275h.setLayoutParams(new AbsListView.LayoutParams(i16, ((i16 * 3) / 8) + 1));
            this.f92276i = (StoreBannerEmojiView) this.f92275h.findViewById(R.id.d_q);
        }
        ListView listView = (ListView) findViewById(android.R.id.list);
        this.f92277m = listView;
        listView.setOnItemClickListener(this);
        if (a7()) {
            this.f92277m.addHeaderView(this.f92274g);
        } else if (b7()) {
            this.f92277m.addHeaderView(this.f92275h);
        }
        this.f92277m.addFooterView(this.f92285u);
        this.f92277m.setAdapter((ListAdapter) this.f92278n);
        this.f92277m.setOnScrollListener(this);
        this.f92278n.getClass();
        Z6();
    }

    public final void j7(String str, int i16) {
        Message messageObtain = Message.obtain();
        messageObtain.getData().putString("product_id", str);
        messageObtain.getData().putInt("status", i16);
        messageObtain.what = 131076;
        s sVar = this.f92317f;
        if (sVar != null) {
            sVar.sendMessage(messageObtain);
        }
    }

    @Override // com.tencent.mm.plugin.emoji.model.s0
    public void m0(ot1.c cVar) {
        gg0 gg0Var;
        String strValueOf;
        gg0 gg0Var2;
        Object[] objArr = new Object[3];
        objArr[0] = cVar.e();
        pt1.i iVar = cVar.f322227c;
        if (TextUtils.isEmpty((iVar == null || (gg0Var2 = iVar.f330603b) == null) ? null : String.valueOf(gg0Var2.A))) {
            strValueOf = "";
        } else {
            pt1.i iVar2 = cVar.f322227c;
            strValueOf = (iVar2 == null || (gg0Var = iVar2.f330603b) == null) ? null : String.valueOf(gg0Var.A);
        }
        objArr[1] = strValueOf;
        objArr[2] = Integer.valueOf(cVar.f());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[onProductClick] productId:%s, productPrice:%s, productStatus:%d", objArr);
        if (cVar.f() == 9) {
            String string = getString(R.string.z4);
            if (isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[showLoadingDialog] acitivity is finished.", null);
            } else {
                this.f92287w = tw4.e1.P(this, getString(R.string.yv), string, true, true, new d(this));
            }
        }
        EmoticonStoreActionStruct emoticonStoreActionStructQ6 = Q6(2, null);
        if ((this instanceof EmojiStoreV3TopicUI) && emoticonStoreActionStructQ6 != null) {
            this.A.f92221k = emoticonStoreActionStructQ6;
        }
        this.A.c(cVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.A.b(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.A = new com.tencent.mm.plugin.emoji.model.u0();
        initView();
        this.f92289y = getIntent().getIntExtra("preceding_scence", 2);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        if (r4.f().b() != null) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().b().add(this);
        }
        EmotionStatusChangeL emotionStatusChangeL = new EmotionStatusChangeL();
        this.B = emotionStatusChangeL;
        emotionStatusChangeL.alive();
        com.tencent.mm.plugin.emoji.model.u0 u0Var = this.A;
        u0Var.f92214d = this;
        u0Var.f92211a = this.f92278n;
        u0Var.f92216f = getN();
        this.A.f92217g = this;
        g7(false, false);
        if (I == null) {
            I = new HashMap();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) I).put(getClass().toString(), Long.valueOf(jCurrentTimeMillis));
    }

    @Override // com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        EmojiStoreVpHeader emojiStoreVpHeader;
        super.onDestroy();
        pt1.b bVar = this.f92278n;
        if (bVar != null) {
            bVar.a();
            this.f92278n = null;
        }
        if (a7() && (emojiStoreVpHeader = this.f92274g) != null) {
            ot1.c0 c0Var = emojiStoreVpHeader.f92451i;
            if (c0Var != null) {
                LinkedList linkedList = c0Var.f322251e;
                if (linkedList != null) {
                    linkedList.clear();
                }
                ArrayList arrayList = c0Var.f322255i;
                if (arrayList != null) {
                    arrayList.clear();
                }
                c0Var.f322254h = true;
                c0Var.f322256m.f322221a = null;
                emojiStoreVpHeader.f92451i = null;
            }
            emojiStoreVpHeader.f92454o = null;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
        this.B.dead();
        rg0.j1.n().f345592b.d(this.E);
        com.tencent.mm.plugin.emoji.model.u0 u0Var = this.A;
        if (u0Var != null) {
            u0Var.f92211a = null;
            u0Var.f92217g = null;
            u0Var.f92214d = null;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (a7() || b7()) {
            if (i16 == 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            i16--;
        }
        if (i16 < 0 || i16 >= this.f92278n.getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            W6(this.f92278n.getItem(i16), i16);
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (TextUtils.isEmpty(str) || !str.equals("delete_group")) {
            return;
        }
        s sVar = this.f92317f;
        if (sVar != null) {
            sVar.removeMessages(131074);
        }
        s sVar2 = this.f92317f;
        if (sVar2 != null) {
            sVar2.sendEmptyMessageDelayed(131074, 50);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        EmojiStoreVpHeader emojiStoreVpHeader;
        super.onPause();
        rg0.j1.n().f345592b.s(411, this);
        rg0.j1.n().f345592b.s(v2helper.EMethodSetNgStrength, this);
        rg0.j1.n().f345592b.s(413, this);
        rg0.j1.n().f345592b.s(717, this);
        rg0.j1.n().f345592b.d(this.f92288x);
        if (a7() && (emojiStoreVpHeader = this.f92274g) != null && emojiStoreVpHeader.f92454o != null) {
            emojiStoreVpHeader.f92455p = false;
            emojiStoreVpHeader.f92454o.removeMessages(0);
        }
        this.D = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        pt1.f fVar;
        EmojiStoreVpHeader emojiStoreVpHeader;
        super.onResume();
        rg0.j1.n().f345592b.a(411, this);
        rg0.j1.n().f345592b.a(v2helper.EMethodSetNgStrength, this);
        rg0.j1.n().f345592b.a(413, this);
        rg0.j1.n().f345592b.a(717, this);
        if (a7() && (emojiStoreVpHeader = this.f92274g) != null) {
            emojiStoreVpHeader.e();
        }
        this.A.f92212b = false;
        pt1.b bVar = this.f92278n;
        if (bVar == null || (fVar = bVar.f330588e) == null) {
            return;
        }
        fVar.d();
        this.f92278n.m();
        if (this.D && (this instanceof EmojiStoreV3TopicUI)) {
            d7(1, null);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = TextUtils.isEmpty(str) ? "" : str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "jacks [onSceneEnd] errType:%d,errCode:%d,errMsg:%s", objArr);
        ProgressDialog progressDialog = this.f92287w;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f92287w.dismiss();
        }
        int type = n1Var.getType();
        if (type == 411) {
            if (n1Var instanceof du1.t) {
                N6(i16, i17, str, (du1.t) n1Var);
                return;
            }
            return;
        }
        if (type == 413) {
            du1.w wVar = (du1.w) n1Var;
            if (i16 == 0 && i17 == 0) {
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                r4.f().b().S0(wVar.f216157f);
                Message message = new Message();
                message.what = 2002;
                message.obj = getContext().getString(R.string.z1);
                s sVar = this.f92317f;
                if (sVar != null) {
                    sVar.sendMessage(message);
                }
            } else {
                Message message2 = new Message();
                message2.what = 2002;
                message2.obj = getContext().getString(R.string.bvr);
                s sVar2 = this.f92317f;
                if (sVar2 != null) {
                    sVar2.sendMessage(message2);
                }
            }
            s sVar3 = this.f92317f;
            if (sVar3 != null) {
                sVar3.sendEmptyMessageDelayed(20001, 800);
                return;
            }
            return;
        }
        if (type != 423) {
            if (type != 717) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.BaseEmojiStoreUI", "unknow scene type", null);
                return;
            } else {
                if (i16 == 0 && i17 == 0) {
                    this.f92286v = null;
                    g7(false, true);
                    return;
                }
                return;
            }
        }
        if (n1Var instanceof du1.l) {
            du1.l lVar = (du1.l) n1Var;
            if (i16 == 0 && i17 == 0) {
                M6(lVar);
                return;
            }
            String str2 = lVar.f216099f;
            String str3 = lVar.f216101h;
            String str4 = lVar.f216100g;
            tw4.e1.t(this, getString(R.string.byo, str4), "", new a(this, str2, str3, str4, lVar.f216103m), new b(this));
            j7(lVar.f216099f, -1);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            if (this.f92283s == 0 || this.f92284t) {
                ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            } else {
                g7(true, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "[onScrollStateChanged] startLoadRemoteEmoji.", null);
            }
        }
        if (i16 == 0 && (this instanceof EmojiStoreV3TopicUI)) {
            d7(1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void r(String str, String str2, String str3, String str4, String str5) {
        this.E = new du1.l(str, str2, str3, str4, str5);
        rg0.j1.n().f345592b.g(this.E);
    }

    @Override // tw4.j5
    public boolean x5() {
        return false;
    }
}
