package com.tencent.mm.msgsubscription.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mw0.f;
import mw0.i;
import mw0.l;
import ow0.g;
import sw0.a;
import sw0.h;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/msgsubscription/api/ISubscribeMsgService$Companion$SubscribeMsgListWrapper", "Landroid/os/Parcelable;", "CREATOR", "mw0/f", "biz-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ISubscribeMsgService$Companion$SubscribeMsgListWrapper implements Parcelable {
    public static final f CREATOR = new f(null);

    /* renamed from: d, reason: collision with root package name */
    public List f67712d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f67713e;

    public ISubscribeMsgService$Companion$SubscribeMsgListWrapper(List subscribeMsgList, boolean z16) {
        o.g(subscribeMsgList, "subscribeMsgList");
        ArrayList arrayList = new ArrayList();
        this.f67712d = arrayList;
        arrayList.addAll(subscribeMsgList);
        this.f67713e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeTypedList(this.f67712d);
        parcel.writeByte(this.f67713e ? (byte) 1 : (byte) 0);
    }

    public ISubscribeMsgService$Companion$SubscribeMsgListWrapper(Parcel parcel) {
        a aVar;
        a aVar2;
        o.g(parcel, "parcel");
        ArrayList arrayList = new ArrayList();
        this.f67712d = arrayList;
        try {
            parcel.readTypedList(arrayList, SubscribeMsgTmpItem.CREATOR);
            this.f67713e = parcel.readByte() != 0;
        } catch (Exception e16) {
            m2.n("MicroMsg.SubscribeMsgListWrapper", e16, "SubscribeMsgListWrapper read parcel exception and clear storage", new Object[0]);
            l lVar = l.f307374a;
            i iVarA = lVar.a("name_biz");
            if (iVarA != null && (aVar2 = ((g) iVarA).f322723a) != null) {
                ((h) aVar2).a();
            }
            i iVarA2 = lVar.a("name_wxa");
            if (iVarA2 == null || (aVar = ((g) iVarA2).f322723a) == null) {
                return;
            }
            ((h) aVar).a();
        }
    }
}
