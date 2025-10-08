package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import dl.u4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class u {

    /* renamed from: b, reason: collision with root package name */
    public final Map f92210b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final EmotionStateChangeEvent f92209a = new EmotionStateChangeEvent();

    public void a(String str, int i16, int i17, String str2) {
        EmotionStateChangeEvent emotionStateChangeEvent = this.f92209a;
        u4 u4Var = emotionStateChangeEvent.f51454g;
        u4Var.f214206a = str;
        u4Var.f214207b = i16;
        u4Var.f214208c = i17;
        u4Var.f214209d = str2;
        emotionStateChangeEvent.e();
        Map map = this.f92210b;
        if (i16 != 6) {
            ((HashMap) map).remove(str);
        } else if (i17 < 0 || i17 >= 100) {
            ((HashMap) map).remove(str);
        } else {
            ((HashMap) map).put(str, Integer.valueOf(i17));
        }
    }

    public int b(String str) {
        Integer num = (Integer) ((HashMap) this.f92210b).get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
