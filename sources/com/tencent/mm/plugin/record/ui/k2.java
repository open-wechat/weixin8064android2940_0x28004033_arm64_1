package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.text.TextUtils;
import android.widget.BaseAdapter;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.TranslateMessageEvent;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ez;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;
import oh3.f3;
import oh3.g3;
import wq4.zk0;

/* loaded from: classes4.dex */
public class k2 {

    /* renamed from: h */
    public static final Pattern f146209h = Pattern.compile("[a-zA-z]");

    /* renamed from: i */
    public static final Pattern f146210i = Pattern.compile("[\u4e00-\u9fa5]");

    /* renamed from: j */
    public static final Pattern f146211j = Pattern.compile("[\\p{P}\\s]");

    /* renamed from: k */
    public static final Pattern f146212k = Pattern.compile("[0-9]");

    /* renamed from: a */
    public Context f146213a;

    /* renamed from: b */
    public BaseAdapter f146214b;

    /* renamed from: c */
    public a f146215c;

    /* renamed from: d */
    public boolean f146216d;

    /* renamed from: e */
    public SettingsTranslateLanguageRequest f146217e = null;

    /* renamed from: f */
    public final IListener f146218f;

    /* renamed from: g */
    public final IListener f146219g;

    public k2(Context context, BaseAdapter baseAdapter, a aVar) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        TranslateHelper$2 translateHelper$2 = new TranslateHelper$2(this, b0Var);
        this.f146218f = translateHelper$2;
        IListener<ChangeTranslateLanguageEvent> iListener = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.record.ui.TranslateHelper$3
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int iD1;
                ChangeTranslateLanguageEvent changeTranslateLanguageEvent = (ChangeTranslateLanguageEvent) iEvent;
                k2 k2Var = this.f146119d;
                SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = k2Var.f146217e;
                String str = settingsTranslateLanguageRequest == null ? null : settingsTranslateLanguageRequest.f63859e;
                if (settingsTranslateLanguageRequest == null) {
                    iD1 = -1;
                } else {
                    Map map = settingsTranslateLanguageRequest.f63860f;
                    iD1 = x8.D1(map == null ? null : (String) map.get("TranslateHelper.SettingsRequestExtKey.MsgPosition"), 0);
                }
                m2.s("MicroMsg.TranslateHelper", "changeTransLangListener, eventSessionId: " + changeTranslateLanguageEvent.f51382g.f212272a + ", requestMsgId: " + str + ", requestMsgPosition: " + iD1, null);
                if (str != null && TextUtils.equals(str, changeTranslateLanguageEvent.f51382g.f212272a)) {
                    k2Var.f146217e = null;
                    k2Var.d(iD1, true);
                }
                return false;
            }
        };
        this.f146219g = iListener;
        this.f146213a = context;
        this.f146214b = baseAdapter;
        this.f146215c = aVar;
        translateHelper$2.alive();
        iListener.alive();
    }

    public static boolean b(String str) {
        boolean z16;
        if (x8.K0(str)) {
            return false;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf != -1) {
            str = str.substring(iIndexOf + 1);
        }
        String strReplaceAll = f146212k.matcher(f146211j.matcher(str).replaceAll("")).replaceAll("");
        int length = strReplaceAll.length();
        if (length == 0) {
            return false;
        }
        String strC = com.tencent.mm.sdk.platformtools.k2.c(a3.f181960a);
        if (strC == null) {
            strC = com.tencent.mm.sdk.platformtools.k2.d();
        }
        if (!strC.equals("zh_CN")) {
            return true;
        }
        es2.r rVar = es2.s.f223692a;
        if (x8.K0(strReplaceAll)) {
            z16 = false;
        } else {
            for (char c16 : strReplaceAll.toCharArray()) {
                if (es2.s.a(c16) && !x8.K0((String) es2.s.f223702k.get(String.valueOf(c16)))) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            return true;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < strReplaceAll.length()) {
            int i18 = i16 + 1;
            if (f146210i.matcher(strReplaceAll.substring(i16, i18)).find()) {
                i17++;
            }
            i16 = i18;
        }
        return ((float) i17) / ((float) length) < 1.0f;
    }

    public f3 a(int i16) {
        Iterator it = this.f146215c.f146121b.f319702d.iterator();
        while (it.hasNext()) {
            f3 f3Var = (f3) it.next();
            if (i16 == f3Var.f319687d) {
                return f3Var;
            }
        }
        f3 f3Var2 = new f3();
        f3Var2.f319687d = i16;
        f3Var2.f319688e = 0;
        this.f146215c.f146121b.f319702d.add(f3Var2);
        return f3Var2;
    }

    public byte[] c() {
        g3 g3Var;
        LinkedList linkedList;
        this.f146218f.dead();
        this.f146219g.dead();
        g3 g3Var2 = new g3();
        a aVar = this.f146215c;
        if (aVar != null && (g3Var = aVar.f146121b) != null && (linkedList = g3Var.f319702d) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f3 f3Var = (f3) it.next();
                if (!x8.K0(f3Var.f319689f)) {
                    g3Var2.f319702d.add(f3Var);
                }
            }
        }
        this.f146214b = null;
        this.f146215c = null;
        this.f146213a = null;
        try {
            return g3Var2.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    public void d(int i16, boolean z16) {
        f3 f3VarA = a(i16);
        if (!x8.K0(f3VarA.f319689f) && !z16) {
            f3VarA.f319688e = 2;
            this.f146214b.notifyDataSetChanged();
            return;
        }
        if (i16 >= this.f146215c.f146120a.size()) {
            return;
        }
        TranslateMessageEvent translateMessageEvent = new TranslateMessageEvent();
        ez ezVar = translateMessageEvent.f52241g;
        ezVar.getClass();
        ezVar.f212757c = "" + i16;
        ezVar.f212755a = ((zk0) this.f146215c.f146120a.get(i16)).f416081f;
        ezVar.f212756b = com.tencent.mm.sdk.platformtools.k2.c(this.f146213a);
        com.tencent.mm.protobuf.g gVar = f3VarA.f319691h;
        ezVar.f212760f = gVar != null ? gVar.f181696a : null;
        ezVar.f212758d = 4;
        translateMessageEvent.e();
        f3VarA.f319688e = 1;
        this.f146214b.notifyDataSetChanged();
        this.f146216d = true;
    }
}
