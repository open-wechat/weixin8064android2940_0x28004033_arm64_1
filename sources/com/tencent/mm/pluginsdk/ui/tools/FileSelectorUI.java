package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExitMultiTalkRoomEvent;
import com.tencent.mm.autogen.mmdata.rpt.SendFileInWidgetStruct;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.pluginsdk.ui.LoadingTipsView;
import com.tencent.mm.pluginsdk.ui.pin.PinnedHeaderRecyclerView;
import com.tencent.mm.repairer.config.chatting.RepairerConfigFileSelector;
import com.tencent.mm.repairer.config.chatting.RepairerConfigFileSelectorMaxCount;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.mb;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.wj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

@tw4.a(19)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/FileSelectorUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/pluginsdk/ui/tools/n1", "com/tencent/mm/pluginsdk/ui/tools/o1", "com/tencent/mm/pluginsdk/ui/tools/r1", "com/tencent/mm/pluginsdk/ui/tools/s1", "com/tencent/mm/pluginsdk/ui/tools/z1", "com/tencent/mm/pluginsdk/ui/tools/a2", "com/tencent/mm/pluginsdk/ui/tools/b2", "com/tencent/mm/pluginsdk/ui/tools/c2", "com/tencent/mm/pluginsdk/ui/tools/d2", "com/tencent/mm/pluginsdk/ui/tools/e2", "com/tencent/mm/pluginsdk/ui/tools/f2", "com/tencent/mm/pluginsdk/ui/tools/l2", "app_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public final class FileSelectorUI extends MMSecDataActivity {
    public static final o1 E = new o1(null);
    public static final Map F = ph5.c1.j(new oh5.l(1, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.blu)), new oh5.l(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.bx0)), new oh5.l(4, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.blp)), new oh5.l(3, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cqi)));
    public final e3 A;
    public mb B;
    public boolean C;
    public final AdapterView.OnItemClickListener D;

    /* renamed from: e */
    public int f180930e;

    /* renamed from: f */
    public String f180931f;

    /* renamed from: g */
    public ListView f180932g;

    /* renamed from: i */
    public LoadingTipsView f180934i;

    /* renamed from: m */
    public z1 f180935m;

    /* renamed from: n */
    public com.tencent.mm.ui.tools.t6 f180936n;

    /* renamed from: o */
    public View f180937o;

    /* renamed from: q */
    public boolean f180939q;

    /* renamed from: r */
    public final IListener f180940r;

    /* renamed from: s */
    public boolean f180941s;

    /* renamed from: t */
    public final a2 f180942t;

    /* renamed from: u */
    public TabLayout f180943u;

    /* renamed from: v */
    public View f180944v;

    /* renamed from: w */
    public int f180945w;

    /* renamed from: x */
    public View f180946x;

    /* renamed from: y */
    public final oh5.g f180947y;

    /* renamed from: z */
    public final String f180948z;

    /* renamed from: h */
    public final oh5.g f180933h = oh5.h.a(new m2(this));

    /* renamed from: p */
    public int f180938p = qy1.d.g().c(new RepairerConfigFileSelectorMaxCount());

    public FileSelectorUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f180940r = new IListener<ExitMultiTalkRoomEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI$exitMultiTalkListener$1
            {
                this.__eventId = -2057571736;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExitMultiTalkRoomEvent event = (ExitMultiTalkRoomEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "exit multi talk room event and remove ", null);
                AppCompatActivity context = this.f180949d.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                context.finish();
                return false;
            }
        };
        this.f180941s = true;
        this.f180942t = new a2();
        this.f180945w = 1;
        this.f180947y = oh5.h.a(s2.f181420d);
        this.f180948z = "MMKV_KEY_LAST_SELECTED_TAB";
        this.A = new e3(this);
        this.D = new a3(this);
    }

    public static final void L6(FileSelectorUI fileSelectorUI, int i16) {
        TabLayout tabLayout = fileSelectorUI.f180943u;
        if (tabLayout != null) {
            tabLayout.setVisibility(i16);
            if (i16 == 0) {
                jq4.h hVarO6 = fileSelectorUI.O6();
                PinnedHeaderRecyclerView pinnedHeaderRecyclerView = hVarO6 != null ? hVarO6.f282317o : null;
                if (pinnedHeaderRecyclerView != null) {
                    wj.e(pinnedHeaderRecyclerView, fi5.d.b(fileSelectorUI.getResources().getDimension(R.dimen.d9)));
                }
                ListView listView = fileSelectorUI.f180932g;
                if (listView != null) {
                    wj.e(listView, fi5.d.b(fileSelectorUI.getResources().getDimension(R.dimen.d9)));
                    return;
                } else {
                    kotlin.jvm.internal.o.o("listView");
                    throw null;
                }
            }
            jq4.h hVarO62 = fileSelectorUI.O6();
            PinnedHeaderRecyclerView pinnedHeaderRecyclerView2 = hVarO62 != null ? hVarO62.f282317o : null;
            if (pinnedHeaderRecyclerView2 != null) {
                wj.e(pinnedHeaderRecyclerView2, 0);
            }
            ListView listView2 = fileSelectorUI.f180932g;
            if (listView2 != null) {
                wj.e(listView2, 0);
            } else {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
        }
    }

    public final JSONObject M6(c2 c2Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strE = c2Var.f181107m;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            String str = c2Var.f181103i;
            if (str == null) {
                str = "";
            }
            strE = up4.a.e(str, c2Var.f181102h.toString());
            kotlin.jvm.internal.o.f(strE, "getFileExt(...)");
        }
        jSONObject.put("ext", strE);
        jSONObject.put("bytes", c2Var.f181104j);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6() {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.N6():void");
    }

    public final jq4.h O6() {
        return (jq4.h) this.f180933h.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int P6() {
        /*
            r3 = this;
            com.tencent.mm.pluginsdk.ui.tools.z1 r0 = r3.f180935m
            r1 = 0
            if (r0 == 0) goto L29
            java.util.List r0 = r0.f181539g
            int r0 = r0.size()
            jq4.h r2 = r3.O6()
            if (r2 == 0) goto L26
            iq4.q r2 = r2.f282318p
            if (r2 == 0) goto L1f
            java.util.ArrayList r1 = r2.f272051h
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L1f:
            if (r1 == 0) goto L26
            int r1 = r1.intValue()
            goto L27
        L26:
            r1 = 0
        L27:
            int r0 = r0 + r1
            return r0
        L29:
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.P6():int");
    }

    public final int Q6() {
        z1 z1Var = this.f180935m;
        if (z1Var != null) {
            return z1Var.f181539g.size();
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final void R6(String str, String str2, String str3) {
        int i16 = this.f180930e;
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            setMMTitle(str);
            hideActionBarOperationArea();
            removeSearchMenu();
            getController().u0(true);
            setBackBtn(new b3(this), R.raw.actionbar_icon_dark_back);
            this.C = true;
            String strI = com.tencent.mm.vfs.w6.i(str2, false);
            if (strI != null) {
                str2 = strI;
            }
            kotlin.jvm.internal.o.d(str2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "goToScreenProfile, exportExternalPath is null", null);
            }
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            mb mbVar = new mb(context, str2, str3, 4);
            this.B = mbVar;
            mbVar.d();
            View contentView = getContentView();
            kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) contentView).addView(this.B);
            return;
        }
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().z()) {
            setMMTitle(str);
            hideActionBarOperationArea();
            removeSearchMenu();
            getController().u0(true);
            setBackBtn(new c3(this), R.raw.actionbar_icon_dark_back);
            this.C = true;
            String strI2 = com.tencent.mm.vfs.w6.i(str2, false);
            if (strI2 != null) {
                str2 = strI2;
            }
            kotlin.jvm.internal.o.d(str2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "goToScreenProfile, exportExternalPath is null", null);
            }
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            mb mbVar2 = new mb(context2, str2, str3, 3);
            this.B = mbVar2;
            mbVar2.d();
            View contentView2 = getContentView();
            kotlin.jvm.internal.o.e(contentView2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) contentView2).addView(this.B);
            setRequestedOrientation(4);
        }
    }

    public final void S6(long j16, String str) throws ClassNotFoundException {
        if (!rg0.j1.u().l()) {
            tw4.u7.k(getContext(), null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f180930e);
        intent.setClassName(this, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "gotoAppAttachDownloadUI, msgId:" + j16 + ", talker:" + str, null);
        intent.putExtra("app_msg_id", j16);
        intent.putExtra("msg_talker", str);
        startActivityForResult(intent, 4);
    }

    public final void T6(long j16, String str) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", j16);
        intent.putExtra("key_detail_data_id", str);
        intent.putExtra("show_share", true);
        zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
        AppCompatActivity context = getContext();
        ((yz.q) uVar).getClass();
        vz1.o1.C0(context, ".ui.detail.FavoriteFileDetailUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6() {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.U6():void");
    }

    public final void V6(boolean z16) throws UnsupportedEncodingException {
        l2 l2Var;
        com.tencent.mm.vfs.r6 r6VarD;
        if (!z16) {
            z1 z1Var = this.f180935m;
            if (z1Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            if ((!(3 == z1Var.f181543n) ? null : z1Var.f181542m.d()) != null) {
                z1 z1Var2 = this.f180935m;
                if (z1Var2 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                if (z1Var2.f181543n == 3 && (r6VarD = (l2Var = z1Var2.f181542m).d()) != null) {
                    l2Var.e(r6VarD);
                    z1 z1Var3 = z1Var2.f181544o.f180935m;
                    if (z1Var3 == null) {
                        kotlin.jvm.internal.o.o("adapter");
                        throw null;
                    }
                    z1Var3.j();
                }
                z1 z1Var4 = this.f180935m;
                if (z1Var4 != null) {
                    z1Var4.notifyDataSetChanged();
                    return;
                } else {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
            }
        }
        setResult(-2);
        if (z16) {
            setResult(0);
        }
        finish();
    }

    public final void W6(int i16) {
        iq4.q qVar;
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onMenuSelected. type:" + i16, null);
        a7();
        LoadingTipsView loadingTipsView = this.f180934i;
        if (loadingTipsView != null) {
            loadingTipsView.setVisibility(8);
        }
        View view = this.f180944v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "beforeChooseDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "beforeChooseDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ListView listView = this.f180932g;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView.setVisibility(8);
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView2 = O6().f282317o;
        if (pinnedHeaderRecyclerView2 != null) {
            pinnedHeaderRecyclerView2.setVisibility(8);
        }
        com.tencent.mm.ui.tools.t6 t6Var = this.f180936n;
        if (t6Var != null) {
            t6Var.b();
        }
        boolean z16 = true;
        addSearchMenu(true, this.f180936n);
        this.f180942t.a(i16);
        this.f180945w = i16;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        ((jq4.m) zVar.a(context).a(jq4.m.class)).f282335g = this.f180945w;
        if (i16 == 1) {
            ListView listView2 = this.f180932g;
            if (listView2 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            listView2.setVisibility(0);
            z1 z1Var = this.f180935m;
            if (z1Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            z1Var.o(1);
        } else if (i16 == 2) {
            ListView listView3 = this.f180932g;
            if (listView3 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            listView3.setVisibility(0);
            z1 z1Var2 = this.f180935m;
            if (z1Var2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            z1Var2.o(2);
        } else if (i16 == 3) {
            if (qy1.d.g().c(new RepairerConfigFileSelector()) == 0) {
                removeSearchMenu();
                ListView listView4 = this.f180932g;
                if (listView4 == null) {
                    kotlin.jvm.internal.o.o("listView");
                    throw null;
                }
                listView4.setVisibility(8);
                View view2 = this.f180944v;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "chooseFolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "chooseFolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                AppCompatActivity context2 = getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                ((jq4.s) zVar.a(context2).a(jq4.s.class)).getClass();
            } else {
                z1 z1Var3 = this.f180935m;
                if (z1Var3 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                z1Var3.o(3);
            }
        } else if (i16 == 4) {
            removeSearchMenu();
            ListView listView5 = this.f180932g;
            if (listView5 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            listView5.setVisibility(8);
            O6().c();
            jq4.h hVarO6 = O6();
            if (hVarO6 != null && (pinnedHeaderRecyclerView = hVarO6.f282317o) != null) {
                pinnedHeaderRecyclerView.setVisibility(0);
            }
            jq4.h hVarO62 = O6();
            if (hVarO62 != null && (qVar = hVarO62.f282318p) != null) {
                hVarO62.d(qVar.f272051h.size());
            }
        }
        if (i16 == 1 || i16 == 2) {
            z1 z1Var4 = this.f180935m;
            if (z1Var4 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            if (i16 == 1) {
                z16 = z1Var4.f181540h.f181416h;
            } else if (i16 == 2) {
                z16 = z1Var4.f181541i.f181416h;
            } else if (i16 == 3) {
                z16 = z1Var4.f181542m.f181416h;
            }
            if (z16) {
                if (z1Var4 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                if (z1Var4.getCount() == 0) {
                    LoadingTipsView loadingTipsView2 = this.f180934i;
                    if (loadingTipsView2 != null) {
                        loadingTipsView2.setVisibility(0);
                    }
                    LoadingTipsView loadingTipsView3 = this.f180934i;
                    if (loadingTipsView3 != null) {
                        loadingTipsView3.a();
                        return;
                    }
                    return;
                }
            }
            LoadingTipsView loadingTipsView4 = this.f180934i;
            if (loadingTipsView4 != null) {
                loadingTipsView4.c();
            }
        }
    }

    public final void X6(String str, String str2) {
        boolean zSa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "openFile() called with: path = " + str + ", name = " + str2, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "open file but file not exist", null);
            return;
        }
        String strE = up4.a.e(str, str2);
        int i16 = this.f180930e;
        if (3 == i16 || 4 == i16) {
            if (!wk5.i0.n(strE, "ppt", true) && !wk5.i0.n(strE, "pdf", true) && !wk5.i0.n(strE, "doc", true) && !wk5.i0.n(strE, "docx", true) && !wk5.i0.n(strE, "pptx", true)) {
                tw4.u7.g(this, getResources().getString(R.string.ibk));
                return;
            } else {
                if (str != null) {
                    kotlin.jvm.internal.o.d(strE);
                    R6(str2, str, strE);
                    return;
                }
                return;
            }
        }
        String strO = com.tencent.mm.vfs.w6.o(str);
        if (((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).da(strO)) {
            bv4.m mVarC = bv4.n0.c(vj.j8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            zSa = ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).sa(((pa0.f2) ((vj.j8) mVarC)).aa(str, strO, str2, null), new x74.e(null, 0, 1300, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null));
        } else {
            zSa = false;
        }
        if (zSa) {
            return;
        }
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).fa(this, str, strE, 1);
    }

    public final void Y6() {
        getController().y0(getResources().getString(R.string.sg), new d3(this));
        getController().u0(false);
    }

    public final void Z6() {
        int iP6 = P6();
        jq4.m mVar = (jq4.m) d05.z.f207384a.a(this).a(jq4.m.class);
        mVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorBottomBarUIC", "updateSelectedFileCount() called with: count = " + iP6, null);
        mVar.f282336h = iP6;
        WeButton weButton = mVar.f282333e;
        if (weButton != null) {
            weButton.setEnabled(iP6 > 0);
        }
        mVar.C3();
    }

    public final void a7() {
        int iP6 = P6();
        Z6();
        int i16 = this.f180930e;
        if (3 != i16) {
            int i17 = R.string.i6;
            if (iP6 <= 0) {
                if (1 != i16) {
                    i17 = R.string.ya;
                }
                updateOptionMenuText(1, getString(i17));
                enableOptionMenu(1, false);
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            if (1 != this.f180930e) {
                i17 = R.string.ya;
            }
            sb6.append(getString(i17));
            sb6.append('(');
            sb6.append(iP6);
            sb6.append('/');
            sb6.append(this.f180938p);
            sb6.append(')');
            updateOptionMenuText(1, sb6.toString());
            enableOptionMenu(1, true);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        z1 z1Var = this.f180935m;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        n1 n1Var = z1Var.f181540h;
        if (n1Var.f181333p != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(n1Var.f181333p);
        }
        StringBuffer stringBuffer = new StringBuffer();
        a2 a2Var = this.f180942t;
        Iterator it = a2Var.f181061b.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            stringBuffer.append((String) next);
            if (i16 < r3.size() - 1) {
                stringBuffer.append("|");
            }
            i16 = i17;
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SendFileInWidgetStruct sendFileInWidgetStruct = a2Var.f181060a;
        sendFileInWidgetStruct.f57279o = sendFileInWidgetStruct.b("searchKeyword", string, true);
        sendFileInWidgetStruct.k();
        sendFileInWidgetStruct.o();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return !this.C ? 1 : 4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ad4;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return ph5.q1.h(setImportUIComponents, jq4.s.class);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean isActionbarCenterLayoutMode() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String dataString;
        String string;
        int columnIndex;
        ArrayList arrayList;
        iq4.q qVar;
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onActivityResult() called with: requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent, null);
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView = O6().f282317o;
        int i18 = 2;
        if ((pinnedHeaderRecyclerView != null && pinnedHeaderRecyclerView.getVisibility() == 0) && i16 != 8) {
            jq4.h hVarO6 = O6();
            hVarO6.getClass();
            if (i17 == -2) {
                com.tencent.mm.sdk.platformtools.m2.e("FS.AlbumFileUIC", "critical error!!!", null);
                hVarO6.f282309d.finish();
                return;
            }
            if (i17 == 0 && intent != null) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("preview_image_list");
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(stringArrayListExtra != null ? stringArrayListExtra.size() : 0);
                com.tencent.mm.sdk.platformtools.m2.j("FS.AlbumFileUIC", "paths size: %d.", objArr);
                if (stringArrayListExtra == null || hVarO6.f282318p == null) {
                    return;
                }
                t0.d dVar = new t0.d(0);
                int i19 = 0;
                while (true) {
                    iq4.q qVar2 = hVarO6.f282318p;
                    kotlin.jvm.internal.o.d(qVar2);
                    if (i19 >= qVar2.f272051h.size()) {
                        break;
                    }
                    iq4.q qVar3 = hVarO6.f282318p;
                    kotlin.jvm.internal.o.d(qVar3);
                    Object obj = qVar3.f272051h.get(i19);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    iq4.q qVar4 = hVarO6.f282318p;
                    kotlin.jvm.internal.o.d(qVar4);
                    int iIndexOf = qVar4.f272050g.indexOf((GalleryItem$MediaItem) obj);
                    if (iIndexOf != -1) {
                        dVar.add(Integer.valueOf(iIndexOf));
                    }
                    i19++;
                }
                iq4.q qVar5 = hVarO6.f282318p;
                if (qVar5 != null) {
                    ArrayList arrayList2 = qVar5.f272051h;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "before set selected paths, selected[%s].", arrayList2);
                    arrayList2.clear();
                    FileSelectorUI activity = qVar5.f272047d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ArrayList arrayList3 = ((jq4.m) d05.z.f207384a.a(activity).a(jq4.m.class)).f282337i;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "removeMediaData: size:" + arrayList3.size(), null);
                    Iterator it = arrayList3.iterator();
                    kotlin.jvm.internal.o.f(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        kotlin.jvm.internal.o.f(next, "next(...)");
                        if (((com.tencent.mm.pluginsdk.ui.v0) next).h() == 2) {
                            it.remove();
                        }
                    }
                    Iterator<String> it5 = stringArrayListExtra.iterator();
                    while (it5.hasNext()) {
                        String next2 = it5.next();
                        kotlin.jvm.internal.o.f(next2, "next(...)");
                        String str = next2;
                        GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(0, 0L, str, "", "");
                        if (ft2.p0.k() != null) {
                            int iIndexOf2 = ft2.p0.k().indexOf(galleryItem$MediaItemB);
                            if (iIndexOf2 >= 0) {
                                Object obj2 = ft2.p0.k().get(iIndexOf2);
                                kotlin.jvm.internal.o.f(obj2, "get(...)");
                                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) obj2;
                                arrayList2.add(galleryItem$MediaItem);
                                ((jq4.m) d05.z.f207384a.a(activity).a(jq4.m.class)).f282337i.add(new com.tencent.mm.pluginsdk.ui.v0(null, galleryItem$MediaItem, null, 5, null));
                            } else {
                                String lowerCase = str.toLowerCase();
                                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                                if (wk5.i0.l(lowerCase, "mp4", false)) {
                                    GalleryItem$MediaItem galleryItem$MediaItemB2 = GalleryItem$MediaItem.b(2, 0L, str, "", "");
                                    arrayList2.add(galleryItem$MediaItemB2);
                                    ((jq4.m) d05.z.f207384a.a(activity).a(jq4.m.class)).f282337i.add(new com.tencent.mm.pluginsdk.ui.v0(null, galleryItem$MediaItemB2, null, 5, null));
                                } else {
                                    GalleryItem$MediaItem galleryItem$MediaItemB3 = GalleryItem$MediaItem.b(1, 0L, str, "", "");
                                    arrayList2.add(galleryItem$MediaItemB3);
                                    ((jq4.m) d05.z.f207384a.a(activity).a(jq4.m.class)).f282337i.add(new com.tencent.mm.pluginsdk.ui.v0(null, galleryItem$MediaItemB3, null, 5, null));
                                }
                            }
                        }
                    }
                }
                iq4.q qVar6 = hVarO6.f282318p;
                if (qVar6 != null) {
                    ArrayList arrayList4 = qVar6.f272051h;
                    int size = arrayList4.size();
                    for (int i26 = 0; i26 < size; i26++) {
                        Object obj3 = arrayList4.get(i26);
                        kotlin.jvm.internal.o.f(obj3, "get(...)");
                        int iIndexOf3 = qVar6.f272050g.indexOf((GalleryItem$MediaItem) obj3);
                        if (iIndexOf3 != -1) {
                            dVar.add(Integer.valueOf(iIndexOf3));
                        }
                    }
                    Iterator it6 = dVar.iterator();
                    while (true) {
                        t0.h hVar = (t0.h) it6;
                        if (!hVar.hasNext()) {
                            break;
                        }
                        Object next3 = hVar.next();
                        kotlin.jvm.internal.o.f(next3, "next(...)");
                        qVar6.notifyItemChanged(((Number) next3).intValue());
                    }
                }
                hVarO6.d(stringArrayListExtra.size());
                return;
            }
            return;
        }
        if (i16 == 4 && intent != null) {
            String stringExtra = intent.getStringExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            String stringExtra2 = intent.getStringExtra(DownloadInfo.FILENAME);
            String stringExtra3 = intent.getStringExtra("fileExt");
            if (!wk5.i0.n(stringExtra3, "ppt", true) && !wk5.i0.n(stringExtra3, "pdf", true) && !wk5.i0.n(stringExtra3, "doc", true) && !wk5.i0.n(stringExtra3, "docx", true) && !wk5.i0.n(stringExtra3, "pptx", true)) {
                if (intent.getBooleanExtra("resLoadFailed", false)) {
                    tw4.u7.g(this, getResources().getString(R.string.cex));
                    return;
                } else {
                    tw4.u7.g(this, getResources().getString(R.string.ibk));
                    return;
                }
            }
            if (stringExtra2 == null || stringExtra == null || stringExtra3 == null) {
                return;
            }
            R6(stringExtra2, stringExtra, stringExtra3);
            return;
        }
        if (i16 == 0 && i17 == -1) {
            return;
        }
        if (i16 == 2) {
            ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
            f.h(this, i16, i17, intent, true, R.string.brq, R.string.brr, 1);
            tw4.u7.makeText(this, R.string.cen, 0).show();
            return;
        }
        if (i16 == 8) {
            Object objB = nt0.k2.d().c("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST", true).b("INTENT_KEY_DATA_LIST");
            ArrayList<com.tencent.mm.pluginsdk.ui.v0> arrayList5 = objB instanceof ArrayList ? (ArrayList) objB : null;
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onActivityResult: dataList:" + Integer.valueOf(arrayList5.size()), null);
            z1 z1Var = this.f180935m;
            if (z1Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            List list = z1Var.f181539g;
            if (list != null) {
                list.clear();
            }
            iq4.q qVar7 = O6().f282318p;
            ArrayList arrayList6 = qVar7 != null ? qVar7.f272051h : null;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            for (com.tencent.mm.pluginsdk.ui.v0 v0Var : arrayList5) {
                if (v0Var.h() == 1) {
                    c2 c2Var = v0Var.f181565d;
                    if (c2Var == null) {
                        continue;
                    } else {
                        z1 z1Var2 = this.f180935m;
                        if (z1Var2 == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        List list2 = z1Var2.f181539g;
                        if (list2 != null) {
                            list2.add(c2Var);
                        }
                    }
                } else if (v0Var.h() == 2) {
                    GalleryItem$MediaItem galleryItem$MediaItem2 = v0Var.f181566e;
                    if (galleryItem$MediaItem2 != null) {
                        iq4.q qVar8 = O6().f282318p;
                        ArrayList arrayList7 = qVar8 != null ? qVar8.f272051h : null;
                        if (arrayList7 != null) {
                            arrayList7.add(galleryItem$MediaItem2);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "onActivityResult: item error:" + v0Var, null);
                }
            }
            if (!this.f180939q) {
                z1 z1Var3 = this.f180935m;
                if (z1Var3 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                z1Var3.notifyDataSetChanged();
                jq4.h hVarO62 = O6();
                if (hVarO62 != null && (qVar = hVarO62.f282318p) != null) {
                    qVar.notifyDataSetChanged();
                }
            }
            if (intent != null) {
                W6(intent.getIntExtra("RESULT_KEY_LAST_SELECTED_TAB", 0));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                W6(this.f180945w);
            }
            a7();
            if (intent != null && intent.getBooleanExtra("RESULT_KEY_ACTION_SEND", false)) {
                N6();
                return;
            }
            return;
        }
        if (i16 == 14 && i17 == -1) {
            if (intent == null || (dataString = intent.getDataString()) == null) {
                Toast.makeText(getContext(), getString(R.string.cen), 0).show();
                return;
            }
            if (com.tencent.mm.vfs.w6.l(dataString) <= 0) {
                Toast.makeText(getContext(), getString(R.string.cex), 0).show();
                return;
            }
            Cursor cursorQuery = getContext().getContentResolver().query(Uri.parse(dataString), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) == -1) ? "" : cursorQuery.getString(columnIndex);
                    ai5.b.a(cursorQuery, null);
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        ai5.b.a(cursorQuery, th6);
                        throw th7;
                    }
                }
            } else {
                string = "";
            }
            String strE = up4.a.e(dataString, string == null ? "" : string);
            kotlin.jvm.internal.o.f(strE, "getFileExt(...)");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onActivityResult: ext:" + strE + " path:" + dataString + " fileTitle:" + string + " ext:" + strE, null);
            int i27 = this.f180930e;
            if (3 == i27 || 4 == i27) {
                if (!((HashSet) up4.a.f374735a).contains(strE.toLowerCase())) {
                    tw4.u7.g(this, getResources().getString(R.string.ibk));
                    return;
                } else if (dataString.length() > 0) {
                    R6(string != null ? string : "", dataString, strE);
                    return;
                }
            }
            long j16 = ho.c.j();
            long jL = com.tencent.mm.vfs.w6.l(dataString);
            if (jL >= j16) {
                ((kp4.e) ((e00.j) bv4.n0.c(e00.j.class))).aa(strE, jL, 2, 3, this.f180931f);
                tw4.u7.makeText(getContext(), getString(R.string.cf8, com.tencent.mm.sdk.platformtools.x8.e0(j16)), 0).show();
                return;
            }
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ArrayList arrayList8 = ((jq4.m) d05.z.f207384a.a(context).a(jq4.m.class)).f282337i;
            Iterator it7 = arrayList8.iterator();
            kotlin.jvm.internal.o.f(it7, "iterator(...)");
            while (it7.hasNext()) {
                Object next4 = it7.next();
                kotlin.jvm.internal.o.f(next4, "next(...)");
                com.tencent.mm.pluginsdk.ui.v0 v0Var2 = (com.tencent.mm.pluginsdk.ui.v0) next4;
                c2 c2Var2 = v0Var2.f181565d;
                if (c2Var2 != null && c2Var2.f181142b == 5 && wk5.i0.o(c2Var2.f181103i, dataString, false, i18, null)) {
                    c2 c2Var3 = v0Var2.f181565d;
                    arrayList = arrayList8;
                    if (c2Var3.f181104j == com.tencent.mm.vfs.w6.l(dataString) && c2Var3.f181102h.equals(string)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onActivityResult: remove:" + c2Var3.f181103i, null);
                        it7.remove();
                    }
                } else {
                    arrayList = arrayList8;
                }
                arrayList8 = arrayList;
                i18 = 2;
            }
            ArrayList arrayList9 = arrayList8;
            if (arrayList9.size() >= this.f180938p) {
                AppCompatActivity context2 = getContext();
                int i28 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context2);
                b4Var.f198353c = getString(R.string.cf9, Integer.valueOf(this.f180938p));
                b4Var.b(R.raw.icons_filled_info);
                b4Var.c();
                return;
            }
            c2 c2Var4 = new c2(0L, null, 0L, null, null, null, 0L, 0, false, null, false, false, 4095, null);
            c2Var4.f181103i = dataString;
            c2Var4.f181104j = com.tencent.mm.vfs.w6.l(dataString);
            c2Var4.f181102h = string != null ? string : "";
            c2Var4.f181107m = strE;
            c2Var4.f181142b = 5;
            c2Var4.f181108n = true;
            arrayList9.add(new com.tencent.mm.pluginsdk.ui.v0(c2Var4, null, null, 6, null));
            a7();
            ((jq4.m) d05.z.f207384a.a(this).a(jq4.m.class)).B3(true);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        mb mbVar;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!this.C || (mbVar = this.B) == null || mbVar == null) {
            return;
        }
        mbVar.a();
        mbVar.b();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f180931f = getIntent().getStringExtra("TO_USER");
        this.f180930e = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        int intExtra = getIntent().getIntExtra("INTENT_MAX_SELECT_COUNT", 0);
        if (intExtra <= 0) {
            intExtra = qy1.d.g().c(new RepairerConfigFileSelectorMaxCount());
        }
        this.f180938p = intExtra;
        setMMTitle(getString(R.string.dcq));
        setActionbarColor(getResources().getColor(R.color.aaw));
        Y6();
        hideActionbarLine();
        getWindow().setNavigationBarColor(getResources().getColor(R.color.BW_93));
        int i16 = this.f180930e;
        if (3 == i16 || 4 == i16) {
            com.tencent.mm.sdk.event.d dVar = com.tencent.mm.sdk.event.d.f181880d;
            IListener iListener = this.f180940r;
            if (!dVar.b(iListener)) {
                iListener.alive();
            }
        } else {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((jq4.m) d05.z.f207384a.a(context).a(jq4.m.class)).f282338m = new t2(this);
        }
        U6();
        this.f180946x = findViewById(R.id.m0v);
        String string = getString(R.string.cet);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        y0 y0Var = new y0(string, R.raw.icons_outlined_copy, R.color.FG_0, 1);
        String string2 = getString(R.string.ceu);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        y0 y0Var2 = new y0(string2, R.raw.icons_outlined_favorites, R.color.FG_0, 2);
        String string3 = getString(R.string.cev);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        ArrayList arrayListD = ph5.c0.d(y0Var, y0Var2, new y0(string3, R.raw.icons_outlined_folder, R.color.FG_0, 3));
        int i17 = this.f180930e;
        if (3 != i17 || 1 != i17) {
            String string4 = getString(R.string.ces);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            arrayListD.add(new y0(string4, R.raw.icons_outlined_album, R.color.FG_0, 4));
        }
        this.f180935m = new z1(this);
        View viewFindViewById = findViewById(R.id.e24);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ListView");
        ListView listView = (ListView) viewFindViewById;
        this.f180932g = listView;
        z1 z1Var = this.f180935m;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        listView.setAdapter((ListAdapter) z1Var);
        ListView listView2 = this.f180932g;
        if (listView2 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView2.setOnTouchListener(new u2(this));
        ListView listView3 = this.f180932g;
        if (listView3 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView3.setOnItemClickListener(this.D);
        ListView listView4 = this.f180932g;
        if (listView4 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView4.setOnScrollListener(new v2(this));
        View viewFindViewById2 = findViewById(R.id.qu6);
        this.f180944v = viewFindViewById2;
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f180934i = (LoadingTipsView) findViewById(R.id.imn);
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView = O6().f282317o;
        if (pinnedHeaderRecyclerView != null) {
            pinnedHeaderRecyclerView.setVisibility(8);
        }
        O6().f282327y = new w2(this);
        View viewFindViewById3 = findViewById(R.id.mew);
        this.f180937o = viewFindViewById3;
        if (viewFindViewById3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view = this.f180937o;
        if (view != null) {
            view.setOnClickListener(x2.f181504d);
        }
        com.tencent.mm.ui.tools.t6 t6Var = new com.tencent.mm.ui.tools.t6(true, true);
        this.f180936n = t6Var;
        t6Var.f197216i = new z2(this);
        addSearchMenu(true, t6Var);
        a7();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onCreate, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        com.tencent.mm.ui.f.b((TextView) findViewById(R.id.ou), R.dimen.b);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FileSelectorUI);
        aVar.Rd(this, "FileSelectorUI");
        aVar.ae(this, 4, 28579);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        jq4.h hVarO6 = O6();
        if (hVarO6 != null) {
            ft2.p0.j().f(hVarO6);
            ft2.p0.b();
        }
        this.f180940r.dead();
        com.tencent.mm.ui.tools.t6 t6Var = this.f180936n;
        if (t6Var != null) {
            t6Var.b();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", kc.a());
        jSONObject.put("selectedTabType", this.f180945w);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f180930e);
        Object value = ((oh5.n) this.f180947y).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((com.tencent.mm.sdk.platformtools.r4) value).putString(this.f180948z, jSONObject.toString());
        nt0.k2.d().e("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4) {
            if (i16 != 82) {
                return super.onKeyDown(i16, event);
            }
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "onKeyDown back", null);
        setMMTitle(getString(R.string.dcq));
        if (this.C) {
            mb mbVar = this.B;
            if (mbVar != null) {
                mbVar.c();
            }
            mb mbVar2 = this.B;
            if (mbVar2 != null) {
                mbVar2.removeAllViews();
            }
            View contentView = getContentView();
            kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) contentView).removeView(this.B);
            Y6();
            setRequestedOrientation(1);
            addSearchMenu(true, this.f180936n);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markExitDuringProfileUI", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 2L, 1L);
            this.C = false;
        } else {
            V6(false);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            return;
        }
        isDestroyed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jq4.m mVar = (jq4.m) d05.z.f207384a.a(context).a(jq4.m.class);
        boolean z16 = true;
        String string = getString(1 == this.f180930e ? R.string.i6 : R.string.ya);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        mVar.getClass();
        WeButton weButton = mVar.f282333e;
        if (weButton != null) {
            weButton.setText(string);
        }
        int i16 = this.f180930e;
        if (i16 != 1 && i16 != 0) {
            z16 = false;
        }
        if (z16) {
            View view = this.f180946x;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            PinnedHeaderRecyclerView pinnedHeaderRecyclerView = O6().f282317o;
            if (pinnedHeaderRecyclerView != null) {
                wj.d(pinnedHeaderRecyclerView, getResources().getDimensionPixelSize(R.dimen.dn));
            }
            ListView listView = this.f180932g;
            if (listView != null) {
                wj.d(listView, getResources().getDimensionPixelSize(R.dimen.dn));
                return;
            } else {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
        }
        View view2 = this.f180946x;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        PinnedHeaderRecyclerView pinnedHeaderRecyclerView2 = O6().f282317o;
        if (pinnedHeaderRecyclerView2 != null) {
            wj.d(pinnedHeaderRecyclerView2, 0);
        }
        ListView listView2 = this.f180932g;
        if (listView2 != null) {
            wj.d(listView2, 0);
        } else {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(hq4.b.class);
        set.add(jq4.m.class);
    }
}
