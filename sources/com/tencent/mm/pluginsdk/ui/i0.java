package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class i0 {

    /* renamed from: a */
    public final int f180417a;

    /* renamed from: b */
    public final boolean f180418b;

    /* renamed from: c */
    public final int f180419c;

    /* renamed from: d */
    public final boolean f180420d;

    /* renamed from: e */
    public final boolean f180421e;

    /* renamed from: f */
    public final boolean f180422f;

    /* renamed from: g */
    public final int f180423g;

    /* renamed from: h */
    public final boolean f180424h;

    public i0(String str, Context context) {
        this.f180417a = -7829368;
        this.f180418b = false;
        this.f180419c = -1593835521;
        this.f180420d = false;
        this.f180421e = false;
        this.f180422f = false;
        this.f180423g = 0;
        this.f180424h = false;
        Map mapC = da.c(str, "chatbg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatBgAttr", "parse chatbgattr failed, values is null", null);
            return;
        }
        try {
            x8.q1(Integer.valueOf((String) mapC.get(".chatbg.$version")));
            if (((String) mapC.get(".chatbg.$time_color")) == null) {
                return;
            }
            this.f180417a = (int) x8.k1(Long.valueOf(Long.parseLong((String) mapC.get(".chatbg.$time_color"), 16)), context.getResources().getColor(R.color.FG_2));
            this.f180418b = x8.n1(Boolean.valueOf((String) mapC.get(".chatbg.$time_show_shadow_color")));
            this.f180419c = (int) x8.k1(Long.valueOf(Long.parseLong((String) mapC.get(".chatbg.$time_shadow_color"), 16)), 0L);
            this.f180420d = x8.n1(Boolean.valueOf((String) mapC.get(".chatbg.$time_show_background")));
            this.f180421e = x8.n1(Boolean.valueOf((String) mapC.get(".chatbg.$time_light_background")));
            x8.k1(Long.valueOf(Long.parseLong((String) mapC.get(".chatbg.$voice_second_color"), 16)), -16777216L);
            this.f180422f = x8.n1(Boolean.valueOf((String) mapC.get(".chatbg.$voice_second_show_shadow_color")));
            this.f180423g = (int) x8.k1(Long.valueOf(Long.parseLong((String) mapC.get(".chatbg.$voice_second_shadow_color"), 16)), 0L);
            this.f180424h = x8.n1(Boolean.valueOf((String) mapC.get(".chatbg.$voice_second_show_background")));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatBgAttr", "parse chatbgattr failed", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatBgAttr", e16, "", new Object[0]);
        }
    }
}
