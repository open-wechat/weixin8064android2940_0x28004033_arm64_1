package cw0;

import aw0.e2;
import com.tencent.mm.autogen.events.MediaInfoRptEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.pj;
import rg0.j1;

/* loaded from: classes14.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MediaInfoRptEvent mediaInfoRptEvent = (MediaInfoRptEvent) iEvent;
        if (mediaInfoRptEvent == null) {
            return false;
        }
        pj pjVar = mediaInfoRptEvent.f51838g;
        String strSubstring = pjVar.f213849g;
        try {
            if (strSubstring.endsWith(".tmp")) {
                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(".tmp"));
                m2.j("MediaInfoRptEventIListener", "media info event path[%s, %s]", strSubstring, pjVar.f213849g);
            }
        } catch (Exception unused) {
        }
        j1.e().j(new e2(strSubstring, pjVar.f213850h, pjVar.f213843a, pjVar.f213844b, pjVar.f213845c, pjVar.f213846d, pjVar.f213851i, pjVar.f213847e, pjVar.f213848f, pjVar.f213852j, pjVar.f213853k, pjVar.f213854l));
        return false;
    }
}
