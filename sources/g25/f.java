package g25;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import b45.b0;
import b45.d0;
import b45.u5;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import ds2.r;
import ds2.t;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import nt0.b2;
import p53.s1;
import ph5.p0;
import rd5.t0;
import tw4.e1;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class f extends k43.k implements x43.a {

    /* renamed from: d, reason: collision with root package name */
    public l43.k f235318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // x43.a
    public void H2(l43.k mediaInfo, String userName) {
        o.g(mediaInfo, "mediaInfo");
        o.g(userName, "userName");
        this.f235318d = mediaInfo;
        if (!(userName.length() == 0)) {
            a aVar = new a(this, userName, mediaInfo);
            cn.a aVarK3 = K3(mediaInfo);
            if (aVarK3 == null) {
                m2.e("MediaGallery.DiskForwardComponent", "openConfirmDialog return, model invalid", null);
                return;
            }
            t tVar = new t();
            tVar.f215825a = aVar;
            tVar.f215829e.f215830a = 8;
            b0 b0Var = (b0) n0.c(b0.class);
            if (b0Var != null) {
                b0Var.aa(getActivity(), aVarK3, userName, tVar);
                return;
            }
            return;
        }
        int iOrdinal = mediaInfo.getType().ordinal();
        if (iOrdinal == 1) {
            ds2.b0 b0Var2 = (ds2.b0) n0.c(ds2.b0.class);
            AppCompatActivity activity = getActivity();
            cn.a aVarK32 = K3(mediaInfo);
            r rVar = new r();
            rVar.f215817b = 1001;
            ((d0) b0Var2).da(activity, aVarK32, rVar);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        ds2.b0 b0Var3 = (ds2.b0) n0.c(ds2.b0.class);
        AppCompatActivity activity2 = getActivity();
        cn.a aVarK33 = K3(mediaInfo);
        r rVar2 = new r();
        rVar2.f215817b = 1;
        rVar2.f215819d.f215830a = 9;
        ((d0) b0Var3).da(activity2, aVarK33, rVar2);
    }

    public final cn.a K3(l43.k kVar) {
        int iOrdinal = kVar.getType().ordinal();
        if (iOrdinal == 1) {
            ey4.a aVar = new ey4.a();
            String strF = kVar.f();
            boolean z16 = x8.f182599a;
            aVar.s(strF != null ? strF : "");
            return aVar;
        }
        if (iOrdinal != 2) {
            return null;
        }
        d53.c cVarA = kVar.a();
        rz4.a aVar2 = new rz4.a();
        String str = cVarA != null ? cVarA.f208199b : null;
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        aVar2.o(str);
        String strF2 = kVar.f();
        aVar2.s(strF2 != null ? strF2 : "");
        aVar2.r((cVarA != null ? (int) cVarA.f208201d : 0) / 1000);
        return aVar2;
    }

    public final void L3(String str, String str2, l43.k kVar) {
        if (kVar == null) {
            m2.e("MediaGallery.DiskForwardComponent", "onUserConfirmed return, data null", null);
            return;
        }
        int iOrdinal = kVar.getType().ordinal();
        Collection collectionI0 = p0.f327427d;
        if (iOrdinal == 1) {
            if (x8.K0(str)) {
                return;
            }
            List listE = new wk5.t(",").e(str, 0);
            if (!listE.isEmpty()) {
                ListIterator listIterator = listE.listIterator(listE.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            String[] strArr = (String[]) collectionI0.toArray(new String[0]);
            if (strArr.length == 0) {
                m2.s("MediaGallery.DiskForwardComponent", "want to send record msg, but toUser is null", null);
                return;
            }
            r3 r3VarP = e1.P(getActivity(), "", getString(R.string.cax), true, false, null);
            o.f(r3VarP, "showProgressDlg(...)");
            ((t0) t0.f344539d).g(new c(strArr, this, kVar, str2, new d(r3VarP)));
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        r3 r3VarP2 = e1.P(getActivity(), "", getString(R.string.cax), true, false, null);
        o.f(r3VarP2, "showProgressDlg(...)");
        e eVar = new e(r3VarP2);
        if (x8.K0(str)) {
            return;
        }
        List listE2 = new wk5.t(",").e(str, 0);
        if (!listE2.isEmpty()) {
            ListIterator listIterator2 = listE2.listIterator(listE2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                if (!(((String) listIterator2.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        String[] strArr2 = (String[]) collectionI0.toArray(new String[0]);
        e25.c cVar = kVar instanceof e25.c ? (e25.c) kVar : null;
        if (cVar == null) {
            m2.e("MediaGallery.DiskForwardComponent", "parser recordMediaInfo null", null);
            return;
        }
        String strF = cVar.f();
        String strH = cVar.h();
        for (String str3 : strArr2) {
            AppCompatActivity activity = getActivity();
            zk0 zk0Var = cVar.f218074a;
            q5.j(activity, str3, strF, strH, zk0Var.f416120y, "", eVar, zk0Var.f416086h2);
            if (!x8.K0(str2)) {
                ((u5) s1.a()).Fa(str3, str2, b2.A(str3), 0);
            }
        }
        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, getActivity(), null, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(i16, i17, intent);
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("Select_Conv_User")) == null) {
            stringExtra = "";
        }
        if (intent != null && (stringExtra2 = intent.getStringExtra("custom_send_text")) != null) {
            str = stringExtra2;
        }
        if (intent != null) {
            if (!(stringExtra.length() == 0)) {
                if (1 == i16 && -1 == i17) {
                    L3(stringExtra, str, this.f235318d);
                    return;
                } else {
                    if (1001 == i16 && -1 == i17) {
                        L3(stringExtra, str, this.f235318d);
                        return;
                    }
                    return;
                }
            }
        }
        m2.e("MediaGallery.DiskForwardComponent", "onActivityResult return, data invalid. toUsers: ".concat(stringExtra), null);
    }
}
