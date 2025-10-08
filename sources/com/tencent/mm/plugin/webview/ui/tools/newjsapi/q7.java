package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public final class q7 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q7 f176347d = new q7();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020e A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0227 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024b A[Catch: Exception -> 0x03f5, TRY_LEAVE, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x025f A[Catch: Exception -> 0x029a, TryCatch #2 {Exception -> 0x029a, blocks: (B:114:0x0253, B:116:0x025f, B:120:0x0267, B:122:0x026f, B:124:0x0279, B:126:0x027f, B:121:0x026a), top: B:188:0x0253 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026a A[Catch: Exception -> 0x029a, TryCatch #2 {Exception -> 0x029a, blocks: (B:114:0x0253, B:116:0x025f, B:120:0x0267, B:122:0x026f, B:124:0x0279, B:126:0x027f, B:121:0x026a), top: B:188:0x0253 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02be A[Catch: Exception -> 0x03f3, LOOP:1: B:139:0x02bc->B:140:0x02be, LOOP_END, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d1 A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2 A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f5 A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02f8 A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fe A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0315 A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032d A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x033d A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x035d A[Catch: Exception -> 0x03f3, TryCatch #6 {Exception -> 0x03f3, blocks: (B:129:0x028e, B:130:0x0297, B:134:0x02a1, B:136:0x02ab, B:138:0x02b1, B:140:0x02be, B:141:0x02c7, B:142:0x02c9, B:144:0x02d1, B:145:0x02da, B:147:0x02e2, B:148:0x02e8, B:150:0x02f5, B:152:0x02fa, B:154:0x02fe, B:156:0x0304, B:161:0x0311, B:163:0x0315, B:164:0x031a, B:166:0x032d, B:168:0x0331, B:170:0x033d, B:172:0x0341, B:174:0x035d, B:176:0x0365, B:151:0x02f8), top: B:195:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0100 A[Catch: Exception -> 0x03f5, TRY_ENTER, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0143 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0162 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171 A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f A[Catch: Exception -> 0x03f5, TryCatch #5 {Exception -> 0x03f5, blocks: (B:35:0x00f8, B:38:0x0100, B:40:0x010c, B:42:0x0112, B:44:0x0118, B:46:0x011e, B:48:0x0124, B:50:0x012a, B:52:0x013d, B:54:0x0143, B:56:0x0149, B:57:0x014d, B:59:0x0153, B:61:0x0159, B:62:0x015c, B:64:0x0162, B:66:0x0168, B:67:0x016b, B:69:0x0171, B:85:0x01bc, B:92:0x01ef, B:100:0x0206, B:102:0x020e, B:104:0x0219, B:106:0x0227, B:108:0x0233, B:109:0x023e, B:111:0x0246, B:112:0x024b, B:70:0x017f, B:72:0x018a, B:73:0x0190, B:75:0x0198, B:77:0x01a1, B:78:0x01a3, B:80:0x01ab, B:82:0x01b4, B:84:0x01b8), top: B:194:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0202  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r30, gj4.y2 r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.q7.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return j61.s0.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "openLiteApp";
    }

    public final boolean e(String str, String str2) {
        List listI0;
        if (str != null) {
            if (!(str.length() == 0)) {
                if (str2 != null) {
                    if (!(str2.length() == 0)) {
                        List listE = new wk5.t("\\.").e(str, 0);
                        boolean zIsEmpty = listE.isEmpty();
                        List listI02 = ph5.p0.f327427d;
                        if (zIsEmpty) {
                            listI0 = listI02;
                        } else {
                            ListIterator listIterator = listE.listIterator(listE.size());
                            while (listIterator.hasPrevious()) {
                                if (!(((String) listIterator.previous()).length() == 0)) {
                                    listI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                                    break;
                                }
                            }
                            listI0 = listI02;
                        }
                        String[] strArr = (String[]) listI0.toArray(new String[0]);
                        List listE2 = new wk5.t("\\.").e(str2, 0);
                        if (!listE2.isEmpty()) {
                            ListIterator listIterator2 = listE2.listIterator(listE2.size());
                            while (true) {
                                if (!listIterator2.hasPrevious()) {
                                    break;
                                }
                                if (!(((String) listIterator2.previous()).length() == 0)) {
                                    listI02 = ph5.n0.I0(listE2, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            }
                        }
                        String[] strArr2 = (String[]) listI02.toArray(new String[0]);
                        int iMin = Math.min(strArr.length, strArr2.length);
                        for (int i16 = 0; i16 < iMin; i16++) {
                            if (!kotlin.jvm.internal.o.b(strArr[i16], strArr2[i16])) {
                                if (strArr[i16].length() > strArr2[i16].length()) {
                                    return true;
                                }
                                return strArr[i16].length() >= strArr2[i16].length() && strArr[i16].compareTo(strArr2[i16]) > 0;
                            }
                        }
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
