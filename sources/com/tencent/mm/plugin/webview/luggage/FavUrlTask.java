package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.ReaderAppOperationEvent;
import com.tencent.mm.autogen.events.SnsfillEventInfoEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import dl.gx;
import dl.pp;

/* loaded from: classes9.dex */
public class FavUrlTask extends MainProcessTask {
    public static final Parcelable.Creator<FavUrlTask> CREATOR = new m();

    /* renamed from: f */
    public int f172080f;

    /* renamed from: g */
    public Bundle f172081g;

    /* renamed from: h */
    public boolean f172082h;

    /* renamed from: i */
    public boolean f172083i;

    /* renamed from: m */
    public int f172084m;

    /* renamed from: n */
    public int f172085n;

    /* renamed from: o */
    public boolean f172086o;

    public /* synthetic */ FavUrlTask(Parcel parcel, m mVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f172080f = parcel.readInt();
        this.f172081g = parcel.readBundle();
        this.f172082h = parcel.readByte() == 1;
        this.f172083i = parcel.readByte() == 1;
        this.f172084m = parcel.readInt();
        this.f172085n = parcel.readInt();
        this.f172086o = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        boolean zJ;
        int i16 = this.f172080f;
        if (i16 != 1) {
            if (i16 == 2) {
                FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                favoriteOperationEvent.f51591g.f212390a = 35;
                favoriteOperationEvent.e();
                return;
            }
            if (i16 == 3) {
                oq4.l.g("favorite");
                this.f172086o = true;
                return;
            }
            if (i16 != 4) {
                return;
            }
            DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
            long j16 = this.f172081g.getLong("fav_local_id", -1L);
            dl.x3 x3Var = deleteFavoriteEvent.f51431g;
            x3Var.f214546a = j16;
            x3Var.f214548c = 11;
            deleteFavoriteEvent.e();
            Long lValueOf = Long.valueOf(x3Var.f214546a);
            dl.y3 y3Var = deleteFavoriteEvent.f51432h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavUrlTask", "do del fav web url, local id %d, result %B", lValueOf, Boolean.valueOf(y3Var.f214624a));
            this.f172083i = y3Var.f214624a;
            return;
        }
        Bundle bundle = this.f172081g;
        if (bundle == null) {
            return;
        }
        long j17 = bundle.getLong("msg_id", Long.MIN_VALUE);
        String string = this.f172081g.getString("msg_talker");
        String string2 = this.f172081g.getString("sns_local_id");
        int i17 = this.f172081g.getInt("news_svr_id", 0);
        String string3 = this.f172081g.getString("news_svr_tweetid");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (Long.MIN_VALUE != j17) {
            d4Var.f212563g = this.f172081g.getInt("message_index", 0);
            ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
            zJ = com.tencent.mm.pluginsdk.model.x1.j(doFavoriteEvent, j17, string);
        } else if (!x8.K0(string2)) {
            SnsfillEventInfoEvent snsfillEventInfoEvent = new SnsfillEventInfoEvent();
            gx gxVar = snsfillEventInfoEvent.f52192g;
            gxVar.f212969b = string2;
            gxVar.f212970c = doFavoriteEvent;
            gxVar.f212968a = this.f172081g.getString("rawUrl");
            snsfillEventInfoEvent.e();
            zJ = snsfillEventInfoEvent.f52193h.f213094a;
        } else {
            if (i17 == 0) {
                this.f172082h = true;
                return;
            }
            ReaderAppOperationEvent readerAppOperationEvent = new ReaderAppOperationEvent();
            pp ppVar = readerAppOperationEvent.f51994g;
            ppVar.f213862a = 3;
            ppVar.f213863b = doFavoriteEvent;
            ppVar.f213864c = i17;
            ppVar.f213865d = string3;
            readerAppOperationEvent.e();
            zJ = readerAppOperationEvent.f51995h.f213940a;
        }
        if (zJ) {
            String string4 = this.f172081g.getString("prePublishId");
            boolean z16 = x8.f182599a;
            if (string4 == null) {
                string4 = "";
            }
            String strA = nt0.k2.a(string4);
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            i2VarC.i("sendAppMsgScene", 2);
            i2VarC.i("preChatName", this.f172081g.getString("preChatName"));
            i2VarC.i("preMsgIndex", Integer.valueOf(this.f172081g.getInt("preMsgIndex")));
            i2VarC.i("prePublishId", string4);
            i2VarC.i("preUsername", this.f172081g.getString("preUsername"));
            i2VarC.i("getA8KeyScene", this.f172081g.getString("getA8KeyScene"));
            i2VarC.i("referUrl", this.f172081g.getString("referUrl"));
            Bundle bundle2 = this.f172081g.getBundle("jsapiargs");
            if (bundle2 != null) {
                i2VarC.i("adExtStr", bundle2.getString("key_snsad_statextstr"));
            }
            d4Var.f212564h = strA;
            doFavoriteEvent.e();
        } else {
            if (d4Var.f212568l == 0) {
                d4Var.f212568l = R.string.cak;
            }
            doFavoriteEvent.e();
        }
        this.f172084m = doFavoriteEvent.f51438h.f212683a;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f172080f);
        parcel.writeBundle(this.f172081g);
        parcel.writeByte(this.f172082h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f172083i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f172084m);
        parcel.writeInt(this.f172085n);
        parcel.writeByte(this.f172086o ? (byte) 1 : (byte) 0);
    }

    public FavUrlTask() {
    }

    private FavUrlTask(Parcel parcel) {
        q(parcel);
    }
}
