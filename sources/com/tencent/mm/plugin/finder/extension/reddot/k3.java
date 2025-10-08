package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k3 f99819d = new k3();

    public k3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        LinkedList linkedList2 = null;
        JSONObject jSONObjectF = m3.f(r4.H, iw1.c0.clicfg_finder_reddot_freq_ctrl_find_tab_path_config, null, 2, null);
        try {
            if (jSONObjectF != null) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectF.optJSONArray("FindEntrance");
                    if (jSONArrayOptJSONArray != null) {
                        linkedList = new LinkedList();
                        try {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i16 = 0; i16 < length; i16++) {
                                Object obj = jSONArrayOptJSONArray.get(i16);
                                String str = obj instanceof String ? (String) obj : null;
                                if (!(str == null || str.length() == 0)) {
                                    linkedList.add(str);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        linkedList = null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "get FindEntrance find tab redDot path list=" + linkedList + '!', null);
                    linkedList2 = linkedList;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqControlHandler", "getFindTabRedDotPathList " + e16.getMessage(), null);
                }
            }
        } catch (Throwable unused2) {
        }
        return linkedList2 == null ? ph5.c0.i("FinderEntrance", "FinderLiveEntrance", "Listen.Entrance", "NewLife.Entrance", "Search.Entrance", "Game.Entrance") : linkedList2;
    }
}
