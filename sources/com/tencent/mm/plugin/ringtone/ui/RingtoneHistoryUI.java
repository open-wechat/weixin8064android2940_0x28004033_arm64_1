package com.tencent.mm.plugin.ringtone.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI;
import com.tencent.mm.plugin.ringtone.uic.b3;
import com.tencent.mm.plugin.ringtone.uic.f;
import com.tencent.mm.plugin.ringtone.uic.v;
import com.tencent.mm.plugin.ringtone.uic.z1;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dm3.a;
import hm3.e;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import nt0.b2;
import ph5.q1;
import tw4.u7;
import zl3.b;
import zl3.m;
import zl3.n;
import zl3.q;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/ui/RingtoneHistoryUI;", "Lcom/tencent/mm/plugin/ringtone/uic/BaseRingtoneUI;", "<init>", "()V", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RingtoneHistoryUI extends BaseRingtoneUI {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f148999e = 0;

    public static final void L6(RingtoneHistoryUI ringtoneHistoryUI) {
        List data;
        ringtoneHistoryUI.getClass();
        z zVar = z.f207384a;
        q qVar = (q) zVar.a(ringtoneHistoryUI).a(q.class);
        AppCompatActivity activity = qVar.getActivity();
        o.g(activity, "activity");
        ((z1) zVar.a(activity).a(z1.class)).B3();
        l.d(qVar.getLifecycleScope(), null, null, new n(null), 3, null);
        m mVar = (m) zVar.a(ringtoneHistoryUI).a(m.class);
        WxRecyclerAdapter wxRecyclerAdapter = mVar.f446184g;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f200364u.clear();
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = mVar.f446184g;
        if (wxRecyclerAdapter2 != null && (data = wxRecyclerAdapter2.getData()) != null) {
            data.clear();
        }
        WxRecyclerAdapter wxRecyclerAdapter3 = mVar.f446184g;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyDataSetChanged();
        }
        a.a(2L, "", 0L);
        mVar.D3();
        ((b) zVar.a(ringtoneHistoryUI).a(b.class)).clear();
        u7.h(ringtoneHistoryUI, ringtoneHistoryUI.getResources().getText(R.string.f46326sn).toString());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45425ch0;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, ph5.z.y0(new Class[]{v.class, b.class, q.class, m.class, z1.class, b3.class, f.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.fwf);
        setBackBtn(new hm3.a(this));
        if (b2.X()) {
            addTextOptionMenu(0, getString(R.string.fwd), new hm3.b(this));
        } else {
            addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new e(this));
        }
    }
}
