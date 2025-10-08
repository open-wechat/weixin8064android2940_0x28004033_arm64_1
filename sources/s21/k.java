package s21;

/* loaded from: classes8.dex */
public class k extends f {

    /* renamed from: f, reason: collision with root package name */
    public final String f351489f;

    public k(String str, String str2, String str3) {
        super(str, str2);
        this.f351489f = str3;
        c("SOAPACTION", "\"" + str2 + "#" + this.f351483b + "\"");
        d();
    }

    @Override // s21.d
    public String a() {
        StringBuilder sb6 = new StringBuilder("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"yes\"?><s:Envelope s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\" xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body>");
        String strReplace = this.f351489f.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;").replace(" ", "&nbsp;").replace("'", "&apos;");
        sb6.append("<u:" + this.f351483b + " xmlns:u=\"" + this.f351485d + "\">\n<InstanceID>0</InstanceID>\n<CurrentURI>" + strReplace + "</CurrentURI>\n<CurrentURIMetaData>" + ("&lt;DIDL-Lite xmlns=&quot;urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/&quot; xmlns:upnp=&quot;urn:schemas-upnp-org:metadata-1-0/upnp/&quot; xmlns:dc=&quot;http://purl.org/dc/elements/1.1/&quot; xmlns:sec=&quot;http://www.sec.co.kr/&quot;&gt;&lt;item id=&quot;123&quot; parentID=&quot;-1&quot; restricted=&quot;1&quot;&gt;&lt;upnp:storageMedium&gt;UNKNOWN&lt;/upnp:storageMedium&gt;&lt;upnp:writeStatus&gt;UNKNOWN&lt;/upnp:writeStatus&gt;&lt;dc:title&gt;Video&lt;/dc:title&gt;&lt;dc:creator&gt;QGame&lt;/dc:creator&gt;&lt;upnp:class&gt;object.item.videoItem&lt;/upnp:class&gt;&lt;res protocolInfo=&quot;http-get:*:video/*:DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000&quot;&gt;" + strReplace.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;").replace(" ", "&nbsp;").replace("'", "&apos;") + "&lt;/res&gt;&lt;/item&gt;&lt;/DIDL-Lite&gt;") + "</CurrentURIMetaData>\n</u:SetAVTransportURI>\n");
        sb6.append("</s:Body></s:Envelope>");
        return sb6.toString();
    }

    @Override // s21.f
    public String b() {
        return "SetAVTransportURI";
    }
}
