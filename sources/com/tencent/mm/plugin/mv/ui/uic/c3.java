package com.tencent.mm.plugin.mv.ui.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.component.UIComponent;
import wq4.f72;
import wq4.i72;
import wq4.lg4;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class c3 extends UIComponent {

    /* renamed from: d */
    public gl.b8 f142259d;

    /* renamed from: e */
    public i72 f142260e;

    /* renamed from: f */
    public final androidx.lifecycle.j0 f142261f;

    /* renamed from: g */
    public final androidx.lifecycle.g0 f142262g;

    /* renamed from: h */
    public final lh4 f142263h;

    /* renamed from: i */
    public int f142264i;

    /* renamed from: m */
    public final oh5.g f142265m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142260e = new i72();
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        this.f142261f = j0Var;
        this.f142262g = j0Var;
        this.f142263h = new lh4();
        this.f142264i = 3;
        this.f142265m = oh5.h.a(z2.f142747d);
    }

    public final androidx.lifecycle.j0 B3() {
        return (androidx.lifecycle.j0) ((oh5.n) this.f142265m).getValue();
    }

    public final boolean C3() {
        Integer num = (Integer) B3().getValue();
        return num != null && num.intValue() == 1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        i72 i72Var;
        FinderObjectDesc objectDesc2;
        f72 mvInfo2;
        i72 i72Var2;
        FinderObjectDesc objectDesc3;
        f72 mvInfo3;
        i72 i72Var3;
        FinderObjectDesc objectDesc4;
        f72 mvInfo4;
        i72 i72Var4;
        gl.b8 b8VarDa = ((x50.m0) ((y50.q0) bv4.n0.c(y50.q0.class))).da(getActivity());
        this.f142259d = b8VarDa;
        if (b8VarDa != null) {
            i72 songInfo = this.f142260e;
            kotlin.jvm.internal.o.g(songInfo, "songInfo");
            songInfo.set(0, b8VarDa.field_songName);
            songInfo.set(1, b8VarDa.field_songSinger);
            songInfo.set(4, b8VarDa.field_songWebUrl);
            songInfo.set(3, b8VarDa.field_appId);
            songInfo.set(2, b8VarDa.field_songWifiUrl);
            songInfo.set(8, b8VarDa.field_songHAlbumUrl);
            songInfo.set(6, b8VarDa.field_songLyric);
            songInfo.set(5, "");
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_track_data");
        lh4 lh4Var = this.f142263h;
        if (byteArrayExtra != null) {
            lh4Var.parseFrom(byteArrayExtra);
        }
        FinderObject finderObject = (FinderObject) lh4Var.getCustom(0);
        if (finderObject != null && (objectDesc4 = finderObject.getObjectDesc()) != null && (mvInfo4 = objectDesc4.getMvInfo()) != null && (i72Var4 = (i72) mvInfo4.getCustom(1)) != null) {
            this.f142260e = i72Var4;
        }
        gl.b8 b8Var = this.f142259d;
        if (b8Var != null) {
            String str = b8Var.field_songHAlbumUrl;
            if (str == null || str.length() == 0) {
                FinderObject finderObject2 = (FinderObject) lh4Var.getCustom(0);
                b8Var.field_songHAlbumUrl = (finderObject2 == null || (objectDesc3 = finderObject2.getObjectDesc()) == null || (mvInfo3 = objectDesc3.getMvInfo()) == null || (i72Var3 = (i72) mvInfo3.getCustom(1)) == null) ? null : i72Var3.getString(8);
            }
            String str2 = b8Var.field_songLyric;
            if (str2 == null || str2.length() == 0) {
                FinderObject finderObject3 = (FinderObject) lh4Var.getCustom(0);
                b8Var.field_songLyric = (finderObject3 == null || (objectDesc2 = finderObject3.getObjectDesc()) == null || (mvInfo2 = objectDesc2.getMvInfo()) == null || (i72Var2 = (i72) mvInfo2.getCustom(1)) == null) ? null : i72Var2.getString(6);
            }
        }
        this.f142264i = getIntent().getIntExtra("key_mv_enter_maker_ui_from_scene", 3);
        if (lh4Var.getInteger(6) <= 0) {
            ((x50.o0) ((y50.r0) bv4.n0.c(y50.r0.class))).getClass();
            int i16 = da3.j2.f209474a;
            lh4Var.set(6, 8192);
            FinderObject finderObject4 = (FinderObject) lh4Var.getCustom(0);
            if (finderObject4 != null && (objectDesc = finderObject4.getObjectDesc()) != null && (mvInfo = objectDesc.getMvInfo()) != null && (i72Var = (i72) mvInfo.getCustom(1)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerDataUIC", "syncBeatTrack duration:" + i72Var.getInteger(14), null);
                lg4 lg4Var = new lg4();
                lg4Var.f404045d = i72Var.getString(5);
                lg4Var.f404046e = i72Var.getString(0);
                lg4Var.f404047f = i72Var.getString(1);
                lg4Var.f404049h = i72Var.getString(2);
                lg4Var.f404048g = i72Var.getString(4);
                lg4Var.f404050i = i72Var.getInteger(14);
                lg4Var.f404051m = i72Var;
                kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(za3.j.f443145r.a(lg4Var));
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(mb3.b.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                us4.i.d(((mb3.b) c1VarA).B3(), null, new b3(jVarA, this, null), 1, null);
            }
        }
        this.f142261f.postValue(lh4Var);
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.V(k2Var.i(getContext(), 10, lh4Var.getLong(4) != 0));
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setDraftType(2);
        }
        long j16 = lh4Var.getLong(4);
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        if (finderFeedReportObject2 != null) {
            finderFeedReportObject2.setDraftId((int) j16);
        }
    }
}
