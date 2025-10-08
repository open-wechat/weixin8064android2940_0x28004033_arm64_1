package com.tencent.mm.kara.feature.feature.comm;

import android.text.TextUtils;
import bg0.a0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.Iterator;
import kz2.b;
import nt0.b2;
import of0.a;
import r53.i3;
import rg0.j1;
import yf0.e;

/* loaded from: classes9.dex */
public class SomeoneTagsFeatureGroup extends e {

    @a
    public int count;

    @a
    public int numberOfChatAlert;

    @a
    public int numberOfChatOnlyPrivacy;

    @a
    public int numberOfFemales;

    @a
    public int numberOfHideItsPost;

    @a
    public int numberOfHideMyPost;

    @a
    public int numberOfMales;

    @a
    public int numberOfMuteNotifications;

    @a
    public int numberOfMyContacts;

    @a
    public int numberOfNormalPrivacy;

    @a
    public int numberOfSessionsStickyOnTop;

    @a
    public int numberOfStarred;

    @a
    public float proportionOfChatAlert;

    @a
    public float proportionOfChatOnlyPrivacy;

    @a
    public float proportionOfFemales;

    @a
    public float proportionOfHideItsPost;

    @a
    public float proportionOfHideMyPost;

    @a
    public float proportionOfMales;

    @a
    public float proportionOfMuteNotifications;

    @a
    public float proportionOfMyContacts;

    @a
    public float proportionOfMyMessages;

    @a
    public float proportionOfNormalPrivacy;

    @a
    public float proportionOfSessionsStickyOnTop;

    @a
    public float proportionOfStared;

    @a
    public int sumOfMessages;

    @a
    public int sumOfMyMessages;
    private String userName;

    public SomeoneTagsFeatureGroup(String str) {
        this.userName = str;
    }

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        if (TextUtils.isEmpty(this.userName)) {
            return;
        }
        j1.i();
        Class<i3> cls = i3.class;
        d3 d3VarN = ((u1) ((i3) j1.s(cls))).fa().n(this.userName, true);
        Iterator it = x8.P1(d3VarN.K0().split(",")).iterator();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int iF = 0;
        int iE = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                Iterator it5 = it;
                Iterator it6 = ((b) lz2.a.a()).j(str).iterator();
                while (it6.hasNext()) {
                    String str2 = (String) it6.next();
                    if (!TextUtils.isEmpty(str2)) {
                        i16++;
                        j1.i();
                        Class<i3> cls2 = cls;
                        Iterator it7 = it6;
                        d3 d3VarN2 = ((u1) ((i3) j1.s(cls))).fa().n(str2, true);
                        a0 a0Var = a0.f15205e;
                        i17 += a0Var.b(str2) ? 1 : 0;
                        i18 += d3VarN2.B2() ? 1 : 0;
                        i27 += !d3VarN2.A2() ? 1 : 0;
                        i28 += !a0Var.d(str2) ? 1 : 0;
                        i29 += b2.N(d3VarN2) ? 1 : 0;
                        i38 += !d3VarN2.B2() ? 1 : 0;
                        i39 += d3VarN2.w2() ? 1 : 0;
                        i37 += a0Var.c(d3VarN2) ? 1 : 0;
                        iE += a0Var.e(str2);
                        iF += a0Var.f(str2);
                        i36 += d3VarN2.u2() ? 1 : 0;
                        int i46 = d3VarN.I;
                        if (i46 == 1) {
                            i26++;
                        } else if (i46 == 2) {
                            i19++;
                        }
                        it6 = it7;
                        cls = cls2;
                    }
                }
                it = it5;
            }
        }
        this.count = i16;
        this.numberOfChatAlert = i17;
        this.numberOfChatOnlyPrivacy = i18;
        this.numberOfFemales = i19;
        this.numberOfMales = i26;
        this.numberOfHideMyPost = i27;
        this.numberOfHideItsPost = i28;
        this.numberOfMuteNotifications = i29;
        this.numberOfMyContacts = i36;
        this.numberOfSessionsStickyOnTop = i37;
        this.numberOfNormalPrivacy = i38;
        int i47 = i39;
        this.numberOfStarred = i47;
        int i48 = iF;
        this.sumOfMyMessages = i48;
        int i49 = iE;
        this.sumOfMessages = i49;
        if (i16 > 0) {
            float f16 = i16;
            this.proportionOfChatAlert = i17 / f16;
            this.proportionOfChatOnlyPrivacy = i18 / f16;
            this.proportionOfFemales = i19 / f16;
            this.proportionOfHideItsPost = i28 / f16;
            this.proportionOfHideMyPost = i27 / f16;
            this.proportionOfMales = i26 / f16;
            this.proportionOfMuteNotifications = i29 / f16;
            this.proportionOfMyContacts = i36 / f16;
            this.proportionOfNormalPrivacy = i38 / f16;
            this.proportionOfSessionsStickyOnTop = i37 / f16;
            this.proportionOfStared = i47 / f16;
        }
        if (i49 > 0) {
            this.proportionOfMyMessages = i48 / i49;
        }
    }

    @Override // of0.b
    public String getName() {
        return "tag";
    }
}
