package com.tencent.mm.search.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.protobuf.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import st4.c;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/search/data/SimilarEmojiQueryModel;", "Landroid/os/Parcelable;", "emojisdk-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class SimilarEmojiQueryModel implements Parcelable {
    public static final Parcelable.Creator<SimilarEmojiQueryModel> CREATOR = new c();

    /* renamed from: d */
    public final String f182666d;

    /* renamed from: e */
    public final String f182667e;

    /* renamed from: f */
    public final String f182668f;

    /* renamed from: g */
    public final long f182669g;

    /* renamed from: h */
    public final int f182670h;

    /* renamed from: i */
    public final String f182671i;

    /* renamed from: m */
    public final g f182672m;

    /* renamed from: n */
    public final g f182673n;

    /* renamed from: o */
    public final boolean f182674o;

    /* renamed from: p */
    public final i8 f182675p;

    public SimilarEmojiQueryModel(String query, String emojiMD5, String chatID, long j16, int i16, String toUser, g gVar, g gVar2, boolean z16, i8 i8Var) {
        o.g(query, "query");
        o.g(emojiMD5, "emojiMD5");
        o.g(chatID, "chatID");
        o.g(toUser, "toUser");
        this.f182666d = query;
        this.f182667e = emojiMD5;
        this.f182668f = chatID;
        this.f182669g = j16;
        this.f182670h = i16;
        this.f182671i = toUser;
        this.f182672m = gVar;
        this.f182673n = gVar2;
        this.f182674o = z16;
        this.f182675p = i8Var;
    }

    public final boolean a() {
        String str = this.f182666d;
        return str == null || str.length() == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarEmojiQueryModel)) {
            return false;
        }
        SimilarEmojiQueryModel similarEmojiQueryModel = (SimilarEmojiQueryModel) obj;
        return o.b(this.f182666d, similarEmojiQueryModel.f182666d) && o.b(this.f182667e, similarEmojiQueryModel.f182667e) && o.b(this.f182668f, similarEmojiQueryModel.f182668f) && this.f182669g == similarEmojiQueryModel.f182669g && this.f182670h == similarEmojiQueryModel.f182670h && o.b(this.f182671i, similarEmojiQueryModel.f182671i) && o.b(this.f182672m, similarEmojiQueryModel.f182672m) && o.b(this.f182673n, similarEmojiQueryModel.f182673n) && this.f182674o == similarEmojiQueryModel.f182674o && o.b(this.f182675p, similarEmojiQueryModel.f182675p);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f182666d.hashCode() * 31) + this.f182667e.hashCode()) * 31) + this.f182668f.hashCode()) * 31) + Long.hashCode(this.f182669g)) * 31) + Integer.hashCode(this.f182670h)) * 31) + this.f182671i.hashCode()) * 31;
        g gVar = this.f182672m;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        g gVar2 = this.f182673n;
        int iHashCode3 = (((iHashCode2 + (gVar2 == null ? 0 : gVar2.hashCode())) * 31) + Boolean.hashCode(this.f182674o)) * 31;
        i8 i8Var = this.f182675p;
        return iHashCode3 + (i8Var != null ? i8Var.hashCode() : 0);
    }

    public String toString() {
        return "SimilarEmojiQueryModel(query=" + this.f182666d + ", emojiMD5=" + this.f182667e + ", chatID=" + this.f182668f + ", timestamp=" + this.f182669g + ", scene=" + this.f182670h + ", toUser=" + this.f182671i + ", panelEmojiCtx=" + this.f182672m + ", PageBuff=" + this.f182673n + ", enableSos=" + this.f182674o + ", panelCallbackImpl=" + this.f182675p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeString(this.f182666d);
        dest.writeString(this.f182667e);
        dest.writeString(this.f182668f);
        dest.writeLong(this.f182669g);
        dest.writeInt(this.f182670h);
        dest.writeString(this.f182671i);
    }
}
