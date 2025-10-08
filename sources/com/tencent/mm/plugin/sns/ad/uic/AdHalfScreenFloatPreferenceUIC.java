package com.tencent.mm.plugin.sns.ad.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.SnsAdHalfScreenNotifyFloatPreferenceEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import kotlin.jvm.internal.o;
import ob3.h;
import ob3.j;

/* loaded from: classes9.dex */
public final class AdHalfScreenFloatPreferenceUIC extends j {

    /* renamed from: p */
    public boolean f153497p;

    /* renamed from: q */
    public final AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1 f153498q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1] */
    public AdHalfScreenFloatPreferenceUIC(final AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f153498q = new IListener<SnsAdHalfScreenNotifyFloatPreferenceEvent>(this) { // from class: com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ AdHalfScreenFloatPreferenceUIC f153500e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f153499d);
                this.f153500e = this;
                this.__eventId = 1696111990;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1");
                SnsAdHalfScreenNotifyFloatPreferenceEvent event = (SnsAdHalfScreenNotifyFloatPreferenceEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1");
                o.g(event, "event");
                AppCompatActivity appCompatActivity = this.f153499d;
                MMPreference mMPreference = appCompatActivity instanceof MMPreference ? (MMPreference) appCompatActivity : null;
                AdHalfScreenFloatPreferenceUIC adHalfScreenFloatPreferenceUIC = this.f153500e;
                if (mMPreference != null) {
                    try {
                        SnsMethodCalculate.markStartTimeMs("access$isRegistered$p", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                        boolean z16 = adHalfScreenFloatPreferenceUIC.f153497p;
                        SnsMethodCalculate.markEndTimeMs("access$isRegistered$p", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                        if (z16) {
                            m2.s("AdHalfScreenFloatPreferenceUIC", "adHalfScreenFloatPreferenceUIC, already register dataSetObserver", null);
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$setRegistered$p", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                            adHalfScreenFloatPreferenceUIC.f153497p = true;
                            SnsMethodCalculate.markEndTimeMs("access$setRegistered$p", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                            r preferenceScreen = mMPreference.getPreferenceScreen();
                            h0 h0Var = preferenceScreen instanceof h0 ? (h0) preferenceScreen : null;
                            if (h0Var != null) {
                                h0Var.registerDataSetObserver(adHalfScreenFloatPreferenceUIC.f317674g);
                            }
                        }
                    } catch (IllegalStateException unused) {
                        m2.e("AdHalfScreenFloatPreferenceUIC", "already register dataSetObserver", null);
                    }
                }
                SnsMethodCalculate.markStartTimeMs("access$postUpdate", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                adHalfScreenFloatPreferenceUIC.I3().post(new h(adHalfScreenFloatPreferenceUIC));
                SnsMethodCalculate.markEndTimeMs("access$postUpdate", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
                m2.j("AdHalfScreenFloatPreferenceUIC", "SnsAdHalfScreenNotifyFloatPreference event called", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC$notifyFloatPreferenceListener$1");
                return true;
            }
        };
    }

    @Override // ob3.j, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
        AppCompatActivity activity = getActivity();
        MMPreference mMPreference = activity instanceof MMPreference ? (MMPreference) activity : null;
        if (mMPreference != null) {
            mMPreference.addOnScrollListener(this.f317675h);
            r preferenceScreen = mMPreference.getPreferenceScreen();
            h0 h0Var = preferenceScreen instanceof h0 ? (h0) preferenceScreen : null;
            if (h0Var != null) {
                h0Var.a(this.f317673f);
            }
        }
        alive();
        m2.j("AdHalfScreenFloatPreferenceUIC", "onCreate", null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
        dead();
        m2.j("AdHalfScreenFloatPreferenceUIC", "onDestroy", null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
    }

    @Override // ob3.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
        m2.j("AdHalfScreenFloatPreferenceUIC", "onResume", null);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC");
    }
}
