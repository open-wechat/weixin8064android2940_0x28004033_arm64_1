package com.tencent.mm.plugin.appbrand.ui;

import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.WordingInfo;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.ui.base.preference.Preference;
import dl.f00;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class a1 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f84267a;

    public a1(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84267a = new WeakReference(appBrandAuthorizeUI);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        AppBrandAuthorizeUI appBrandAuthorizeUI;
        String str;
        int i16;
        Object next;
        Object next2;
        super.handleMessage(message);
        int i17 = message.what;
        WeakReference weakReference = this.f84267a;
        if (i17 == 1) {
            AppBrandAuthorizeUI appBrandAuthorizeUI2 = (AppBrandAuthorizeUI) weakReference.get();
            if (appBrandAuthorizeUI2 == null) {
                return;
            }
            SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) message.obj;
            appBrandAuthorizeUI2.M = true;
            if (subscribeMsgSettingData == null) {
                AppBrandAuthorizeUI.M6(appBrandAuthorizeUI2, appBrandAuthorizeUI2.f84079e, null, appBrandAuthorizeUI2.f84080f);
                return;
            } else {
                appBrandAuthorizeUI2.N = subscribeMsgSettingData;
                AppBrandAuthorizeUI.M6(appBrandAuthorizeUI2, appBrandAuthorizeUI2.f84079e, subscribeMsgSettingData, appBrandAuthorizeUI2.f84080f);
                return;
            }
        }
        if (i17 == 2 && (appBrandAuthorizeUI = (AppBrandAuthorizeUI) weakReference.get()) != null) {
            SubscribeMsgRequestResult subscribeMsgRequestResult = (SubscribeMsgRequestResult) message.obj;
            AppBrandAuthorizeUI.O6(appBrandAuthorizeUI);
            if (subscribeMsgRequestResult == null) {
                tw4.u7.makeText(appBrandAuthorizeUI, appBrandAuthorizeUI.getString(R.string.f46471wu), 1).show();
                return;
            }
            SubscribeMsgSettingData subscribeMsgSettingData2 = appBrandAuthorizeUI.N;
            subscribeMsgSettingData2.getClass();
            subscribeMsgSettingData2.f67714d = subscribeMsgRequestResult.f67670p;
            subscribeMsgSettingData2.f67715e = subscribeMsgRequestResult.f67669o;
            WordingInfo wordingInfo = subscribeMsgRequestResult.f67668n;
            if (wordingInfo == null || (str = wordingInfo.f67705h) == null) {
                str = "";
            }
            subscribeMsgSettingData2.f67717g = str;
            ArrayList arrayList = new ArrayList();
            ArrayList<SubscribeMsgTmpItem> arrayList2 = subscribeMsgRequestResult.f67665h;
            Iterator it = arrayList2.iterator();
            while (true) {
                i16 = 0;
                if (!it.hasNext()) {
                    break;
                }
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
                Parcel parcelObtain = Parcel.obtain();
                kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
                subscribeMsgTmpItem.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                arrayList.add(new SubscribeMsgTmpItem(parcelObtain));
                parcelObtain.recycle();
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(subscribeMsgSettingData2.f67716f);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next3 = it5.next();
                int i18 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) next3;
                Iterator it6 = arrayList3.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next2 = it6.next();
                        if (TextUtils.equals(((SubscribeMsgTmpItem) next2).f67683f, subscribeMsgTmpItem2.f67683f)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                SubscribeMsgTmpItem subscribeMsgTmpItem3 = (SubscribeMsgTmpItem) next2;
                if (subscribeMsgTmpItem3 != null) {
                    arrayList3.set(arrayList3.indexOf(subscribeMsgTmpItem3), subscribeMsgTmpItem2);
                }
                i16 = i18;
            }
            subscribeMsgSettingData2.f67716f = arrayList3;
            for (SubscribeMsgTmpItem subscribeMsgTmpItem4 : arrayList2) {
                SubscribeMsgRequestResult subscribeMsgRequestResult2 = subscribeMsgSettingData2.f67718h;
                Iterator it7 = subscribeMsgRequestResult2.f67665h.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        next = it7.next();
                        if (TextUtils.equals(subscribeMsgTmpItem4.f67683f, ((SubscribeMsgTmpItem) next).f67683f)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ArrayList arrayList4 = subscribeMsgRequestResult2.f67665h;
                arrayList4.set(ph5.n0.a0(arrayList4, (SubscribeMsgTmpItem) next), subscribeMsgTmpItem4);
            }
            if (appBrandAuthorizeUI.N.f67714d) {
                Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).h("preference_key_subscribe_msg");
                if (preferenceH != null) {
                    preferenceH.P(appBrandAuthorizeUI.N.f67715e ? "" : appBrandAuthorizeUI.getContext().getString(R.string.a58));
                    ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
                }
            } else {
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).w("preference_key_subscribe_msg");
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeUI.f84085n).notifyDataSetChanged();
            }
            AppBrandAuthorizeUI.U6(appBrandAuthorizeUI.f84081g, appBrandAuthorizeUI.f84079e);
            AppBrandAuthorizeUI.T6(appBrandAuthorizeUI.f84081g, appBrandAuthorizeUI.f84079e);
            UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
            String str2 = appBrandAuthorizeUI.f84083i;
            f00 f00Var = updateWxaOptionsEvent.f52268g;
            f00Var.f212766a = str2;
            f00Var.f212767b = appBrandAuthorizeUI.N.f67715e ? 2 : 1;
            f00Var.f212768c = 1;
            updateWxaOptionsEvent.e();
        }
    }
}
