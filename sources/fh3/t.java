package fh3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ReaderAppOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.pp;
import java.util.ArrayList;
import nt0.ba;

/* loaded from: classes7.dex */
public class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean zA;
        ReaderAppOperationEvent readerAppOperationEvent = (ReaderAppOperationEvent) iEvent;
        pp ppVar = readerAppOperationEvent.f51994g;
        int i16 = ppVar.f213862a;
        if (i16 == 3) {
            DoFavoriteEvent doFavoriteEvent = ppVar.f213863b;
            int i17 = ppVar.f213864c;
            String str = ppVar.f213865d;
            m2.j("MicroMsg.Sns.GetFavDataSource", "fav info, newsSvrid is %d, tweetId is %s", Integer.valueOf(i17), str);
            ArrayList arrayList = (ArrayList) d0.ga().x0(i17, 20);
            if (arrayList.isEmpty()) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
                zA = false;
                readerAppOperationEvent.f51995h.f213940a = zA;
            } else {
                m2.j("MicroMsg.Sns.GetFavDataSource", "fav news msgs", null);
                if (str == null) {
                    str = "";
                }
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    if (str.equals(((ba) arrayList.get(i18)).g())) {
                        zA = q.a(doFavoriteEvent, (ba) arrayList.get(i18), i18);
                        break;
                    }
                }
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
                zA = false;
                readerAppOperationEvent.f51995h.f213940a = zA;
            }
        } else if (i16 == 4) {
            d0.ga().e0(readerAppOperationEvent.f51994g.f213866e);
        }
        return false;
    }
}
