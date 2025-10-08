package com.tencent.mm.chatroom.ui;

import android.database.Cursor;

/* loaded from: classes12.dex */
public class ba implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SelectDateUI f61122d;

    public ba(SelectDateUI selectDateUI) {
        this.f61122d = selectDateUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = SelectDateUI.f61018p;
        SelectDateUI selectDateUI = this.f61122d;
        selectDateUI.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorJ2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().J2(selectDateUI.f61020f);
        try {
            try {
                if (cursorJ2.moveToFirst()) {
                    while (!cursorJ2.isAfterLast()) {
                        if (-1 == selectDateUI.f61022h) {
                            selectDateUI.f61022h = cursorJ2.getLong(0);
                        }
                        km.a aVar = new km.a(cursorJ2.getLong(0));
                        aVar.f291348f = cursorJ2.getLong(1);
                        String string = aVar.toString();
                        if (!selectDateUI.f61021g.containsKey(string)) {
                            selectDateUI.f61021g.put(string, aVar);
                        }
                        cursorJ2.moveToNext();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectDateUI", e16.toString(), null);
            }
            cursorJ2.close();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectDateUI", "[prepareData] time:%s", (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            selectDateUI.f61023i.post(new aa(this));
        } catch (Throwable th6) {
            cursorJ2.close();
            throw th6;
        }
    }
}
