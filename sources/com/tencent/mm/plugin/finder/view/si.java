package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jp1;
import wq4.zn2;

/* loaded from: classes.dex */
public final class si implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125010d;

    public si(int i16, FinderSnsHeaderView finderSnsHeaderView, int i17) {
        this.f125010d = finderSnsHeaderView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String strE0;
        LinkedList list;
        int itemId = menuItem.getItemId();
        FinderSnsHeaderView finderSnsHeaderView = this.f125010d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            oi presenter = finderSnsHeaderView.getPresenter();
            presenter.getClass();
            String str = String.format("%s,%s", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis()), 3}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21529, str);
            Intent intent = new Intent();
            presenter.getClass();
            intent.setClassName((Context) null, "com.tencent.mm.plugin.setting.ui.setting.SettingsPrivacyUI");
            presenter.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(null, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderSnsHeaderPresenter", "goSetting", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            throw null;
        }
        oi presenter2 = finderSnsHeaderView.getPresenter();
        ArrayList arrayListA = presenter2.a(sf2.h1.class);
        ah0.v.N("FinderSnsLiveListExpose", new ni(arrayListA, 61));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(System.currentTimeMillis());
        sb6.append(",2,");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            jp1 liveInfo = ((sf2.h1) it.next()).f355383d.getLiveInfo();
            arrayList2.add(Long.valueOf(liveInfo != null ? liveInfo.getLong(0) : 0L));
        }
        sb6.append(ph5.n0.e0(arrayList2, ";", null, null, 0, null, null, 62, null));
        sb6.append(',');
        sb6.append(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
        sb6.append(',');
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayListA, 10));
        Iterator it5 = arrayListA.iterator();
        while (it5.hasNext()) {
            zn2 snsShareInfo = ((sf2.h1) it5.next()).f355383d.getSnsShareInfo();
            if (snsShareInfo == null || (list = snsShareInfo.getList(3)) == null) {
                strE0 = null;
            } else {
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    arrayList4.add(((FinderContact) it6.next()).getUsername());
                }
                strE0 = ph5.n0.e0(arrayList4, ";", null, null, 0, null, null, 62, null);
            }
            arrayList3.add(strE0);
        }
        sb6.append(ph5.n0.e0(arrayList3, "#", null, null, 0, null, null, 62, null));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21530, sb6.toString());
        presenter2.getClass();
        throw null;
    }
}
