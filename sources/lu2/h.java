package lu2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgSheetCard;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.plugin.game.autogen.chatroom.SheetRow;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class h extends x {
    public gu2.b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    public final gu2.b B() {
        gu2.b bVar = this.Z;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.o.o("binding");
        throw null;
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) {
        MsgContent msgContent;
        ChatroomMsgSheetCard chatroomMsgSheetCard;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgSheetCard = msgContent.chatroom_sheet_card) == null) {
            return;
        }
        B().f256120j.setText(chatroomMsgSheetCard.title);
        aw2.v vVar = new aw2.v();
        vVar.f10146e = false;
        aw2.w wVarA = vVar.a();
        aw2.y.a().e(B().f256113c, chatroomMsgSheetCard.pic_url, wVarA, null);
        String str = chatroomMsgSheetCard.bg_pic_url;
        if (str != null) {
            aw2.y.a().e(null, str, wVarA, new g(this));
        }
        LinkedList<SheetRow> linkedList = chatroomMsgSheetCard.sheet_row_list;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        LinkedList<SheetRow> sheet_row_list = chatroomMsgSheetCard.sheet_row_list;
        kotlin.jvm.internal.o.f(sheet_row_list, "sheet_row_list");
        int i16 = 0;
        for (Object obj : sheet_row_list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            SheetRow sheetRow = (SheetRow) obj;
            if (i16 == 0) {
                LinkedList<String> linkedList2 = sheetRow.sheet_col_list;
                if (linkedList2 != null) {
                    int i18 = 0;
                    for (Object obj2 : linkedList2) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        String str2 = (String) obj2;
                        if (i18 == 0) {
                            B().f256117g.setText(str2);
                        } else if (i18 == 1) {
                            B().f256118h.setText(str2);
                        } else if (i18 == 2) {
                            B().f256119i.setText(str2);
                        }
                        i18 = i19;
                    }
                } else {
                    continue;
                }
            } else {
                LinkedList<String> linkedList3 = sheetRow.sheet_col_list;
                if (linkedList3 != null) {
                    int i26 = 0;
                    for (Object obj3 : linkedList3) {
                        int i27 = i26 + 1;
                        if (i26 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        String str3 = (String) obj3;
                        if (i26 == 0) {
                            B().f256114d.setText(str3);
                        } else if (i26 == 1) {
                            B().f256115e.setText(str3);
                        } else if (i26 == 2) {
                            B().f256116f.setText(str3);
                        }
                        i26 = i27;
                    }
                } else {
                    continue;
                }
            }
            i16 = i17;
        }
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.bet, (ViewGroup) null, false);
        int i16 = R.id.goc;
        RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewInflate, R.id.goc);
        if (relativeLayout != null) {
            i16 = R.id.god;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.god);
            if (linearLayout != null) {
                i16 = R.id.goe;
                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.goe);
                if (linearLayout2 != null) {
                    i16 = R.id.hle;
                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.hle);
                    if (imageView != null) {
                        i16 = R.id.omy;
                        TextView textView = (TextView) q5.b.a(viewInflate, R.id.omy);
                        if (textView != null) {
                            i16 = R.id.omz;
                            TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.omz);
                            if (textView2 != null) {
                                i16 = R.id.f43601on0;
                                TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.f43601on0);
                                if (textView3 != null) {
                                    i16 = R.id.f43602on1;
                                    TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.f43602on1);
                                    if (textView4 != null) {
                                        i16 = R.id.f43603on2;
                                        TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.f43603on2);
                                        if (textView5 != null) {
                                            i16 = R.id.f43604on3;
                                            TextView textView6 = (TextView) q5.b.a(viewInflate, R.id.f43604on3);
                                            if (textView6 != null) {
                                                i16 = R.id.f43605on4;
                                                TextView textView7 = (TextView) q5.b.a(viewInflate, R.id.f43605on4);
                                                if (textView7 != null) {
                                                    this.Z = new gu2.b((FrameLayout) viewInflate, relativeLayout, linearLayout, linearLayout2, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                                    FrameLayout frameLayout = B().f256111a;
                                                    kotlin.jvm.internal.o.f(frameLayout, "getRoot(...)");
                                                    return frameLayout;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // lu2.x
    public void v(View view) {
        MsgContent msgContent;
        ChatroomMsgSheetCard chatroomMsgSheetCard;
        ChatroomMsgPack chatroomMsgPack = this.f300713m;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgSheetCard = msgContent.chatroom_sheet_card) == null || r()) {
            return;
        }
        bu2.y.h(this.f300710g, chatroomMsgSheetCard.jump_info);
    }
}
