package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingFinderProfileEvent;
import dl.xy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class p3 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a */
    public long f96973a;

    /* renamed from: b */
    public int f96974b;

    /* renamed from: c */
    public final /* synthetic */ q3 f96975c;

    public p3(q3 q3Var) {
        this.f96975c = q3Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
        Activity activity;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiteAppStoreUtils", "onDispatch: actionName=" + str + ", json=" + obj + ", instanceId=" + j16 + ", callbackId=" + i16, null);
        if (str != null) {
            int iHashCode = str.hashCode();
            q3 q3Var = this.f96975c;
            if (iHashCode != -427176635) {
                if (iHashCode != -251462746) {
                    if (iHashCode == -153910363 && str.equals("selectMusicFile")) {
                        this.f96973a = j16;
                        this.f96974b = i16;
                        q3Var.getClass();
                        if (obj instanceof JSONObject) {
                            try {
                                String strOptString = ((JSONObject) obj).optString("picker_list");
                                int iOptInt = ((JSONObject) obj).optInt("min_audio_duration", 30);
                                int iOptInt2 = ((JSONObject) obj).optInt("max_audio_duration", Integer.MAX_VALUE);
                                int iOptInt3 = ((JSONObject) obj).optInt("max_file_size", 1073741824);
                                String strOptString2 = ((JSONObject) obj).optString("max_file_size_wording", "");
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLiteAppStoreUtils", "selectMusicFile: pickerName=" + strOptString + ", minAudioDuration=" + iOptInt + ", maxAudioDuration=" + iOptInt2 + ", maxFileSize=" + iOptInt3 + ", maxFileSizeWording=" + strOptString2, null);
                                Intent intent = new Intent();
                                intent.putExtra("MINI_DURATION", iOptInt);
                                intent.putExtra("MAX_DURATION", iOptInt2);
                                intent.putExtra("MAX_FILE_SIZE", iOptInt3);
                                intent.putExtra("MAX_FILE_SIZE_WORDING", strOptString2);
                                if (strOptString != null) {
                                    int iHashCode2 = strOptString.hashCode();
                                    w1 w1Var = w1.f97146a;
                                    if (iHashCode2 != 3052376) {
                                        if (iHashCode2 != 3138974) {
                                            if (iHashCode2 == 3143036 && strOptString.equals("file")) {
                                                intent.putExtra("PICKER_TYPE", 0);
                                                ((j0) bv4.n0.c(j0.class)).Tg(w1Var.b(), intent);
                                            }
                                        } else if (strOptString.equals("feed")) {
                                            intent.putExtra("BIZ_SCENE", 6);
                                            ArrayList<Integer> arrayList = new ArrayList<>();
                                            arrayList.add(5);
                                            intent.putIntegerArrayListExtra("TAB_LIST", arrayList);
                                            intent.putExtra("TITLE", com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eqt));
                                            bv4.m mVarC = bv4.n0.c(j0.class);
                                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                            ((j0) mVarC).Qb(w1Var.b(), intent, 0);
                                        }
                                    } else if (strOptString.equals("chat")) {
                                        String strOptString3 = ((JSONObject) obj).optString("type");
                                        String strOptString4 = ((JSONObject) obj).optString("extension");
                                        intent.putExtra("PICKER_FILE_TYPE", strOptString3);
                                        intent.putExtra("PICKER_FILE_EXTENSION", strOptString4);
                                        intent.putExtra("PICKER_TYPE", 1);
                                        ((j0) bv4.n0.c(j0.class)).Tg(w1Var.b(), intent);
                                    }
                                }
                            } catch (JSONException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("FinderLiteAppStoreUtils", String.valueOf(e16.getMessage()), null);
                            }
                        }
                    }
                } else if (str.equals("finderOriginalStateDeclareAction")) {
                    m5 m5Var = m5.f96902a;
                    if (obj instanceof JSONObject) {
                        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
                        if ((weakReferenceK != null ? (Activity) weakReferenceK.get() : null) == null) {
                            weakReferenceK = com.tencent.mm.app.x.INSTANCE.j();
                        }
                        if (weakReferenceK != null && (activity = (Activity) weakReferenceK.get()) != null) {
                            try {
                                int iOptInt4 = ((JSONObject) obj).optInt("type");
                                String strOptString5 = ((JSONObject) obj).optString("exportId");
                                String strOptString6 = ((JSONObject) obj).optString("nonceId");
                                String strOptString7 = ((JSONObject) obj).optString(gl.d4.COL_USERNAME);
                                int iOptInt5 = ((JSONObject) obj).optInt("mediaType");
                                long jOptLong = ((JSONObject) obj).optLong("feedId");
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOriginalUtil", "[finderOriginalStateDeclareAction] type:" + iOptInt4 + " mediaType:" + iOptInt5 + " exportId:" + strOptString5 + " nonceId:" + strOptString6 + " username:" + strOptString7, null);
                                kotlin.jvm.internal.o.d(strOptString5);
                                q52.u0 u0Var = new q52.u0(activity, iOptInt5, jOptLong, strOptString5, iOptInt4 == 1, 2);
                                u0Var.f333299r = new i5(u0Var, strOptString5, strOptString6, activity, iOptInt4);
                                u0Var.e(false);
                            } catch (JSONException e17) {
                                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderOriginalUtil", String.valueOf(e17.getMessage()), null);
                            }
                        }
                    }
                }
            } else if (str.equals("tingFinderProfileEvent")) {
                q3Var.getClass();
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    String strOptString8 = jSONObject.optString("type");
                    String strOptString9 = jSONObject.optString("listType");
                    if (kotlin.jvm.internal.o.b(strOptString8, "refreshList")) {
                        TingFinderProfileEvent tingFinderProfileEvent = new TingFinderProfileEvent();
                        xy xyVar = tingFinderProfileEvent.f52234g;
                        xyVar.f214608a = strOptString8;
                        xyVar.f214609b = strOptString9;
                        tingFinderProfileEvent.e();
                        com.tencent.mm.plugin.lite.s sVar = q3Var.f97010a;
                        if (sVar != null) {
                            sVar.c(j16, i16, new JSONObject().toString());
                        }
                    } else {
                        com.tencent.mm.plugin.lite.s sVar2 = q3Var.f97010a;
                        if (sVar2 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("errCode", -1);
                            jSONObject2.put("errMsg", "type invalid. " + strOptString8);
                            sVar2.c(j16, i16, jSONObject2.toString());
                        }
                    }
                }
            }
        }
        return true;
    }
}
